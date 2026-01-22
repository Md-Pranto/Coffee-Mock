package com.coffee.server.controller;

import com.coffee.server.model.Member;
import com.coffee.server.service.MemberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping
    public ResponseEntity<?> registerMember(@RequestBody Member member) {
        try {
            Member created = memberService.registerMember(member);
            return ResponseEntity.ok(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/{memberId}/redeem")
    public ResponseEntity<?> redeemPoints(@PathVariable String memberId, @RequestBody Map<String, Object> request) {
        try {
            Integer pointsToUse = (Integer) request.get("pointsToUse");
            // Handle BigDecimal from JSON could be Integer or Double/BigDecimal
            BigDecimal price = new BigDecimal(request.get("price").toString());

            Map<String, Object> result = memberService.redeemPoints(memberId, pointsToUse, price);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
