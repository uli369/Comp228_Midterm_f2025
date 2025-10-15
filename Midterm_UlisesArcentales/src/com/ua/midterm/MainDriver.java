package com.ua.midterm;

//Driver class to test the program
public class MainDriver {
    public static void main(String[] args) {
        // Abstract base class for all types
        HourlyApplicant h1 = new HourlyApplicant("Alex", "Rivera", "123456789", 20.5, 40);
        HourlyApplicant h2 = new HourlyApplicant("Maria", "Lopez", "234567891", 18.0, 35);
        HourlyApplicant h3 = new HourlyApplicant("David", "Chen", "345678912", 25.0, 45);

        CommissionApplicant c1 = new CommissionApplicant("Laura", "Smith", "456789123", 8000, 0.1);
        CommissionApplicant c2 = new CommissionApplicant("John", "Miller", "567891234", 12000, 0.15);
        CommissionApplicant c3 = new CommissionApplicant("Sofia", "Patel", "678912345", 6000, 0.12);

        System.out.println("=== Hourly Applicants ===");
        System.out.println(h1);
        System.out.println(h2);
        System.out.println(h3);

        System.out.println("\n=== Commission Applicants ===");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
    }
}
