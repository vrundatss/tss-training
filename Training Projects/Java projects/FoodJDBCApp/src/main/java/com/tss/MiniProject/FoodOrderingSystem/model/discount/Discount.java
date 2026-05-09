
package com.tss.MiniProject.FoodOrderingSystem.model.discount;

import java.time.LocalDate;

public class Discount {

    private int id;
    private String name;
    private DiscountType type;
    private double value; // % OR flat
    private double minOrderAmount;

    private LocalDate validFrom;
    private LocalDate validTo;

    private boolean active;

    public Discount(){}

    public Discount(int id, String name, DiscountType type,
                    double value, double minOrderAmount,
                    LocalDate validFrom, LocalDate validTo,
                    boolean active) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.value = value;
        this.minOrderAmount = minOrderAmount;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.active = active;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public DiscountType getType() { return type; }
    public double getValue() { return value; }
    public double getMinOrderAmount() { return minOrderAmount; }
    public LocalDate getValidFrom() { return validFrom; }
    public LocalDate getValidTo() { return validTo; }
    public boolean isActive() { return active; }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(DiscountType type) {
        this.type = type;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public void setMinOrderAmount(double minOrderAmount) {
        this.minOrderAmount = minOrderAmount;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}

//package com.tss.MiniProject.FoodOrderingSystem.model.discount;
//
//import java.time.DayOfWeek;
//import java.time.LocalDate;
//
//public class Discount {
//
//    private String id;
//    private String name;
//    private DiscountType type;
//    private double percentage;
//    private double flatAmount;
//    private double minOrderAmount;
//
//    private DayOfWeek dayOfWeek;
//    private LocalDate startDate;
//    private LocalDate endDate;
//
//    private boolean active;
//
//    public Discount(String id, String name, DiscountType type, double percentage,
//                    double flatAmount ,double minOrderAmount, DayOfWeek dayOfWeek,
//                    LocalDate startDate, LocalDate endDate, boolean active) {
//        this.id = id;
//        this.name = name;
//        this.type = type;
//        this.percentage = percentage;
//        this.flatAmount = flatAmount;
//        this.minOrderAmount = minOrderAmount;
//        this.dayOfWeek = dayOfWeek;
//        this.startDate = startDate;
//        this.endDate = endDate;
//        this.active = active;
//    }
//
//    public String getId() {
//        return id;
//    }
//
//    public double getPercentage() {
//        return percentage;
//    }
//
//    public double getMinOrderAmount() {
//        return minOrderAmount;
//    }
//
//    public DayOfWeek getDayOfWeek() {
//        return dayOfWeek;
//    }
//
//    public LocalDate getStartDate() {
//        return startDate;
//    }
//
//    public LocalDate getEndDate() {
//        return endDate;
//    }
//
//    public double getFlatAmount() {
//        return flatAmount;
//    }
//
//    public DiscountType getType() {
//        return type;
//    }
//
//    public boolean isActive() {
//        return active;
//    }
//
//    public String getName() {
//        return name;
//    }
//}