package com.tss.MiniProject.FoodOrderingSystem.model.Address;

public class Address {

    private int address_id;
    private String flatNumber;
    private String area;
    private String city;
    private String pincode;
    private String customerId;

    public Address() {
    }

    public Address(String flatNumber, String area, String city, String pincode, String string, String customerId) {
        this.flatNumber = flatNumber;
        this.area = area;
        this.city = city;
        this.pincode = pincode;
        this.customerId = customerId;
    }

    public int getAddress_id() {
        return address_id;
    }

    public void setAddress_id(int address_id) {
        this.address_id = address_id;
    }

    public String getFlatNumber() {
        return flatNumber;
    }

    public String getArea() {
        return area;
    }

    public String getCity() {
        return city;
    }

    public String getPincode() {
        return pincode;
    }

    public void setFlatNumber(String flatNumber) {
        this.flatNumber = flatNumber;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }


    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    @Override
    public String toString() {
        return flatNumber + ", " + area + ", " + city + " - " + pincode;
    }
}