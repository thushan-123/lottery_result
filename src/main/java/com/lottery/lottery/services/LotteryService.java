package com.lottery.lottery.services;

import com.lottery.lottery.repos.LotteryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LotteryService {

    private final LotteryRepository lotteryRepository;

    public LotteryService(LotteryRepository lotteryRepository) {
        this.lotteryRepository = lotteryRepository;
    }

    public List<?> getAllLotteryResult(){
        return lotteryRepository.findAll();
    }
}
