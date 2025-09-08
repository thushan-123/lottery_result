package com.lottery.lottery.controllers;

import com.lottery.lottery.repos.LotteryRepository;
import com.lottery.lottery.services.GovisethaService;
import com.lottery.lottery.services.JayodaService;
import com.lottery.lottery.services.LotteryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lottery")
@CrossOrigin(
        origins = "*"
)
public class Controller {

    private final GovisethaService govisethaService;
    private final JayodaService jayodaService;
    private final LotteryService lotteryService;

    @Autowired
    public Controller(GovisethaService govisethaService, JayodaService jayodaService, LotteryService lotteryService) {
        this.govisethaService = govisethaService;
        this.jayodaService = jayodaService;
        this.lotteryService = lotteryService;
    }

    @GetMapping("/govisetha")
    public List<?> getAllgovisetha(){
        return govisethaService.getAllGovisethaResult();
    }

    @GetMapping("/jayoda")
    public List<?> getAlljayoda(){
        return jayodaService.getAllJayodaResult();
    }

    @GetMapping("/lotteries")
    public List<?> getAlllotteris(){
        return lotteryService.getAllLotteryResult();
    }
}
