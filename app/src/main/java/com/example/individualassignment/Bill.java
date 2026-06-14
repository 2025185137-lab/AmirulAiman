package com.example.individualassignment;

public class Bill {

    private int id;
    private String month;
    private int unit;
    private double rebate;
    private double totalCharges;
    private double finalCost;

    public Bill(int id,
                String month,
                int unit,
                double rebate,
                double totalCharges,
                double finalCost) {

        this.id = id;
        this.month = month;
        this.unit = unit;
        this.rebate = rebate;
        this.totalCharges = totalCharges;
        this.finalCost = finalCost;
    }

    public int getId() {
        return id;
    }

    public String getMonth() {
        return month;
    }

    public int getUnit() {
        return unit;
    }

    public double getRebate() {
        return rebate;
    }

    public double getTotalCharges() {
        return totalCharges;
    }

    public double getFinalCost() {
        return finalCost;
    }
}