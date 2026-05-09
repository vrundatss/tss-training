package com.tss.MiniProject.FoodOrderingSystem.model.discount;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class Discount {

    private String id;
    private String name;
    private DiscountType type;
    private double percentage;
    private double flatAmount;
    private double minOrderAmount;

    private DayOfWeek dayOfWeek;
    private LocalDate startDate;
    private LocalDate endDate;

    private boolean active;

    public Discount(String id, String name, DiscountType type, double percentage,
                    double flatAmount ,double minOrderAmount, DayOfWeek dayOfWeek,
                    LocalDate startDate, LocalDate endDate, boolean active) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.percentage = percentage;
        this.flatAmount = flatAmount;
        this.minOrderAmount = minOrderAmount;
        this.dayOfWeek = dayOfWeek;
        this.startDate = startDate;
        this.endDate = endDate;
        this.active = active;
    }

    public String getId() {
        return id;
    }

    public double getPercentage() {
        return percentage;
    }

    public double getMinOrderAmount() {
        return minOrderAmount;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public double getFlatAmount() {
        return flatAmount;
    }

    public DiscountType getType() {
        return type;
    }

    public boolean isActive() {
        return active;
    }

    public String getName() {
        return name;
    }
}