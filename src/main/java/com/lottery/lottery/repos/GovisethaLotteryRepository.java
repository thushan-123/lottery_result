package com.lottery.lottery.repos;

import com.lottery.lottery.entity.GovisethaLottery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GovisethaLotteryRepository extends JpaRepository<GovisethaLottery, Integer> {
}
