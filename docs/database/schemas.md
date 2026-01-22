# Database Schema Documentation

## Overview
This database is designed to support the 'Can't Spill the Beans' bonus point system. It manages coffee items, members, and purchase records.

## Tables

### `coffees`
Stores the available coffee items in the shop.

| Field | Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | VARCHAR(50) | PRIMARY KEY | Unique identifier for the coffee. |
| `name` | VARCHAR(255) | UNIQUE, NOT NULL | Name of the coffee (e.g., "Latte"). |
| `price` | DECIMAL(10, 2) | NOT NULL | Price in Taka. Must be positive. |

### `members`
Stores registered loyalty program members.

| Field | Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `member_id` | VARCHAR(50) | PRIMARY KEY | Unique identifier for the member (provided by client). |
| `name` | VARCHAR(255) | NOT NULL | Name of the member. |
| `phone` | VARCHAR(20) | UNIQUE, NOT NULL | Phone number of the member. |
| `points` | INT | DEFAULT 0 | Accumulated bonus points. |

### `purchases`
Records every coffee purchase transaction.

| Field | Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | VARCHAR(50) | PRIMARY KEY | Unique identifier for the purchase. |
| `member_id` | VARCHAR(50) | FOREIGN KEY | ID of the member who made the purchase. |
| `coffee_id` | VARCHAR(50) | FOREIGN KEY | ID of the coffee purchased. |
| `quantity` | INT | NOT NULL | Number of cups purchased. |
| `total_amount` | DECIMAL(10, 2) | NOT NULL | Total cost of the purchase. |
| `points_earned` | INT | NOT NULL | Points earned from this purchase. |
| `created_at` | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Time of purchase. |

## Relationships
- **members** to **purchases**: One-to-Many (One member can have multiple purchases).
- **coffees** to **purchases**: One-to-Many (One coffee type can be purchased many times).
