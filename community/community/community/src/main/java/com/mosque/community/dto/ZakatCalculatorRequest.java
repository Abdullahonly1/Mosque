package com.mosque.community.dto;

import lombok.Data;

@Data
public class ZakatCalculatorRequest {
    private double cashInHand;
    private double savings;
    private double goldInGram;
    private double silverInGram;
    private double businessAssets;
    private double otherAssets;
    private double debts;


    public ZakatCalculatorRequest(double cashInHand, double savings, double goldInGram, double silverInGram, double businessAssets, double otherAssets, double debts) {
        this.cashInHand = cashInHand;
        this.savings = savings;
        this.goldInGram = goldInGram;
        this.silverInGram = silverInGram;
        this.businessAssets = businessAssets;
        this.otherAssets = otherAssets;
        this.debts = debts;
    }


    public double getCashInHand() {
        return cashInHand;
    }

    public void setCashInHand(double cashInHand) {
        this.cashInHand = cashInHand;
    }

    public double getSavings() {
        return savings;
    }

    public void setSavings(double savings) {
        this.savings = savings;
    }

    public double getGoldInGram() {
        return goldInGram;
    }

    public void setGoldInGram(double goldInGram) {
        this.goldInGram = goldInGram;
    }

    public double getSilverInGram() {
        return silverInGram;
    }

    public void setSilverInGram(double silverInGram) {
        this.silverInGram = silverInGram;
    }

    public double getBusinessAssets() {
        return businessAssets;
    }

    public void setBusinessAssets(double businessAssets) {
        this.businessAssets = businessAssets;
    }

    public double getOtherAssets() {
        return otherAssets;
    }

    public void setOtherAssets(double otherAssets) {
        this.otherAssets = otherAssets;
    }

    public double getDebts() {
        return debts;
    }

    public void setDebts(double debts) {
        this.debts = debts;
    }
}
