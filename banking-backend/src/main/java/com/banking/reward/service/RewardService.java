package com.banking.reward.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.common.exception.InvalidRequestException;
import com.banking.common.exception.ResourceNotFoundException;
import com.banking.notification.service.NotificationService;
import com.banking.reward.entity.Reward;
import com.banking.reward.repository.RewardRepository;

@Service
public class RewardService {

    @Autowired
    private RewardRepository rewardRepository;

    @Autowired
    private NotificationService notificationService;

    // 🎁 THIS IS THE REDEEM POINTS METHOD
    public String redeemPoints(Long userId, Integer redeemPoints) {

        Reward reward = rewardRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Reward account not found"));

        if (redeemPoints <= 0) {
            throw new InvalidRequestException("Redeem points must be greater than zero");
        }

        if (reward.getPoints() < redeemPoints) {
            throw new InvalidRequestException("Insufficient reward points");
        }

        // deduct points
        reward.setPoints(reward.getPoints() - redeemPoints);
        rewardRepository.save(reward);

        // create notification
        notificationService.createNotification(
                userId,
                redeemPoints + " reward points redeemed successfully"
        );

        return "Reward points redeemed successfully";
    }

    // optional helper
    public Integer getPoints(Long userId) {
        return rewardRepository.findByUserId(userId)
                .map(Reward::getPoints)
                .orElse(0);
    }
}
