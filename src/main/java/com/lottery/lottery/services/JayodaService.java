package com.lottery.lottery.services;

import com.lottery.lottery.entity.JayodaLottery;
import com.lottery.lottery.repos.JayodaLotteryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JayodaService {

    private final JayodaLotteryRepository jayodaLotteryRepository;

    public JayodaService(JayodaLotteryRepository jayodaLotteryRepository) {
        this.jayodaLotteryRepository = jayodaLotteryRepository;
    }

    public List<?> getAllJayodaResult(){
        return jayodaLotteryRepository.findAll();
    }
}

