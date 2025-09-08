package com.lottery.lottery.repos;

import com.lottery.lottery.entity.JayodaLottery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JayodaLotteryRepository extends JpaRepository<JayodaLottery, Integer> {
}
