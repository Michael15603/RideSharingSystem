/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem;

/**
 *
 * @author Michael
 */
enum VehicleType {
    SEDAN,
    SUV,
    HATCHBACK,
    BIKE
}
public class Vehicle {
        
    private String plateNumber;
    private String brand;
    private String model;
    private String color;
    private VehicleType type;
    private String LicenseNo;
    
    public Vehicle(String plateNumber, String brand, String model, String color) {
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.model = model;
        this.color = color;
       // this.type = type;
    }

    @Override
    public String toString() {
        return "Vehicle{" + "plateNumber=" + plateNumber + ", brand=" + brand + ", model=" + model + ", color=" + color + ", type=" + type + ", LicenseNo=" + LicenseNo + '}';
    }
    
    
}
