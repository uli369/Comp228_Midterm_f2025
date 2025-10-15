package com.ua.midterm;

//Subclass that represents commission based employees
public class CommissionApplicant extends Applicant {
    private double grossSales;
    private double commissionRate;

    public CommissionApplicant(String firstName, String lastName, String socialInsuranceNumber, double grossSales, double commissionRate) {
        super(firstName, lastName, socialInsuranceNumber);
        if (grossSales < 0 || commissionRate <= 0 || commissionRate > 1) {
            throw new IllegalArgumentException("Invalid sales or commission rate");
        }
        this.grossSales = grossSales;
        this.commissionRate = commissionRate;
    }

    public double getGrossSales() { return grossSales; }
    public void setGrossSales(double grossSales) {
        if (grossSales < 0) throw new IllegalArgumentException("Sales cannot be negative");
        this.grossSales = grossSales;
    }

    public double getCommissionRate() { return commissionRate; }
    public void setCommissionRate(double commissionRate) {
        if (commissionRate <= 0 || commissionRate > 1) throw new IllegalArgumentException("Rate must be between 0 and 1");
        this.commissionRate = commissionRate;
    }

    @Override
    public double earnings() {
        return grossSales * commissionRate;
    }

    @Override
    public String toString() {
        return super.toString() + " | Commission: $" + grossSales + " x " + commissionRate + " = $" + earnings();
    }
}
