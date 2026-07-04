package com.mosque.community.dto;

import lombok.Data;

@Data
public class ZakatCalculatorResponse {
    private double totalNisabValue;
    private double zakatAmount;
    private String message;   // যেমন: "আপনার জাকাত দিতে হবে ..."


    public ZakatCalculatorResponse(double totalNisabValue, double zakatAmount, String message) {
        this.totalNisabValue = totalNisabValue;
        this.zakatAmount = zakatAmount;
        this.message = message;
    }


    public double getTotalNisabValue() {
        return totalNisabValue;
    }

    public void setTotalNisabValue(double totalNisabValue) {
        this.totalNisabValue = totalNisabValue;
    }

    public double getZakatAmount() {
        return zakatAmount;
    }

    public void setZakatAmount(double zakatAmount) {
        this.zakatAmount = zakatAmount;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
