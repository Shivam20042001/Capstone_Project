package com.banking.reward.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.banking.reward.service.RewardService;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {

    @Autowired
    private RewardService rewardService;

    @GetMapping("/{userId}")
    public Integer getRewardPoints(@PathVariable Long userId) {
        return rewardService.getPoints(userId);
    }

    @PostMapping("/redeem")
    public String redeem(
            @RequestParam Long userId,
            @RequestParam Integer points) {

        return rewardService.redeemPoints(userId, points);
    }
}
