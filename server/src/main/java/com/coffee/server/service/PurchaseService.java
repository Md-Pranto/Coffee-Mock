package com.coffee.server.service;

import com.coffee.server.model.Coffee;
import com.coffee.server.model.Member;
import com.coffee.server.model.Purchase;
import com.coffee.server.repository.CoffeeRepository;
import com.coffee.server.repository.MemberRepository;
import com.coffee.server.repository.PurchaseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Map;

@Service
public class PurchaseService {

    private final PurchaseRepository purchaseRepository;
    private final MemberRepository memberRepository;
    private final CoffeeRepository coffeeRepository;

    public PurchaseService(PurchaseRepository purchaseRepository, MemberRepository memberRepository,
            CoffeeRepository coffeeRepository) {
        this.purchaseRepository = purchaseRepository;
        this.memberRepository = memberRepository;
        this.coffeeRepository = coffeeRepository;
    }

    @Transactional
    public Map<String, Object> processPurchase(String memberId, String coffeeId, int quantity) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found"));
        Coffee coffee = coffeeRepository.findById(coffeeId)
                .orElseThrow(() -> new IllegalArgumentException("Coffee not found"));

        BigDecimal totalAmount = coffee.getPrice().multiply(BigDecimal.valueOf(quantity));

        // 1 point for every 50 taka
        int pointsEarned = totalAmount.divideToIntegralValue(BigDecimal.valueOf(50)).intValue();

        Purchase purchase = new Purchase();
        purchase.generateId();
        purchase.setMemberId(memberId);
        purchase.setCoffeeId(coffeeId);
        purchase.setQuantity(quantity);
        purchase.setTotalAmount(totalAmount);
        purchase.setPointsEarned(pointsEarned);

        purchaseRepository.save(purchase);

        member.setPoints(member.getPoints() + pointsEarned);
        memberRepository.save(member);

        return Map.of(
                "purchaseId", purchase.getId(),
                "memberId", memberId,
                "coffeeId", coffeeId,
                "quantity", quantity,
                "totalAmount", totalAmount,
                "pointsEarned", pointsEarned,
                "totalPoints", member.getPoints());
    }
}
