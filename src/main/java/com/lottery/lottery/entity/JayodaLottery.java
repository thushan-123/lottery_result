package com.lottery.lottery.entity;

import jakarta.persistence.*;

@Entity
@Table(
        name = "jayoda_results"
)
public class JayodaLottery {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Integer id;
    private String draw_date;
    private String draw_number;
    private String english_leter;
    private String next_jackpot;
    private String wininng_number;

    public JayodaLottery(){

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDraw_date() {
        return draw_date;
    }

    public void setDraw_date(String draw_date) {
        this.draw_date = draw_date;
    }

    public String getDraw_number() {
        return draw_number;
    }

    public void setDraw_number(String draw_number) {
        this.draw_number = draw_number;
    }

    public String getEnglish_letter() {
        return english_leter;
    }

    public void setEnglish_letter(String english_letter) {
        this.english_leter = english_letter;
    }

    public String getNext_jackpot() {
        return next_jackpot;
    }

    public void setNext_jackpot(String next_jackpot) {
        this.next_jackpot = next_jackpot;
    }

    public String getWininng_number() {
        return wininng_number;
    }

    public void setWininng_number(String wininng_number) {
        this.wininng_number = wininng_number;
    }
}
