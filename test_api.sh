#!/bin/bash

BASE_URL="http://localhost:8000"

echo "1. Creating Coffee..."
# Store response to parse ID if possible, or just print it.
# Using grep/sed for simple parsing to stay dependency-free (no jq assumed)
COFFEE_RESP=$(curl -s -X POST "$BASE_URL/coffees" \
  -H "Content-Type: application/json" \
  -d '{"name": "Espresso", "price": 100}')
echo "Response: $COFFEE_RESP"
echo ""

# Extract Coffee ID (simple string extraction)
COFFEE_ID=$(echo $COFFEE_RESP | grep -o 'id":"[^"]*' | cut -d'"' -f3)

echo "2. Registering Member..."
MEMBER_RESP=$(curl -s -X POST "$BASE_URL/members" \
  -H "Content-Type: application/json" \
  -d '{"memberId": "mem001", "name": "John Doe", "phone": "01755555555"}')
echo "Response: $MEMBER_RESP"
echo ""

echo "3. Purchasing Coffee (Qty: 2, should earn 4 points)..."
# 2 * 100 = 200 taka. 200 / 50 = 4 points.
PURCHASE_RESP=$(curl -s -X POST "$BASE_URL/purchase" \
  -H "Content-Type: application/json" \
  -d "{\"memberId\": \"mem001\", \"coffeeId\": \"$COFFEE_ID\", \"quantity\": 2}")
echo "Response: $PURCHASE_RESP"
echo ""

echo "4. Redeeming Points..."
REDEEM_RESP=$(curl -s -X POST "$BASE_URL/members/mem001/redeem" \
  -H "Content-Type: application/json" \
  -d '{"pointsToUse": 2, "price": 100}')
echo "Response: $REDEEM_RESP"
echo ""

echo "Done!"
