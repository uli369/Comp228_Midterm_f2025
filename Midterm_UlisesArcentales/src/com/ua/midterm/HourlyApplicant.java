package com.ua.midterm;

//Subclass that represents hourly employees
public class HourlyApplicant extends Applicant {
    private double wage;
    private double hours;

    public HourlyApplicant(String firstName, String lastName, String socialInsuranceNumber, double wage, double hours) {
        super(firstName, lastName, socialInsuranceNumber);
        if (wage <= 0 || hours < 0) {
            throw new IllegalArgumentException("Wage and hours must be positive");
        }
        this.wage = wage;
        this.hours = hours;
    }

    public double getWage() { return wage; }
    public void setWage(double wage) {
        if (wage <= 0) throw new IllegalArgumentException("Wage must be positive");
        this.wage = wage;
    }

    public double getHours() { return hours; }
    public void setHours(double hours) {
        if (hours < 0) throw new IllegalArgumentException("Hours cannot be negative");
        this.hours = hours;
    }

    @Override
    public double earnings() {
        return wage * hours;
    }

    @Override
    public String toString() {
        return super.toString() + " | Hourly: $" + wage + " x " + hours + " hrs = $" + earnings();
    }
}
