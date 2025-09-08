package com.lottery.lottery.services;

import com.lottery.lottery.repos.GovisethaLotteryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GovisethaService {

    public final GovisethaLotteryRepository govisethaLotteryRepository;

    public GovisethaService(GovisethaLotteryRepository govisethaLotteryRepository) {
        this.govisethaLotteryRepository = govisethaLotteryRepository;
    }

    public List<?> getAllGovisethaResult(){
        return govisethaLotteryRepository.findAll();
    }
}
