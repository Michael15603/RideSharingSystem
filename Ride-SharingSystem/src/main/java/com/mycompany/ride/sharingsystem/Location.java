/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem;

/**
 *
 * @author Michael
 */
public class Location {
    
    private double Longitude;
    private double Latitude;
    
    Location(double x , double y)
    {
        this.Latitude=y;
        this.Longitude=x;
    }

    public double getLongitude() {
        return Longitude;
    }

    public double getLatitude() {
        return Latitude;
    }

    public void setLongitude(double Longitude) {
        this.Longitude = Longitude;
    }

    public void setLatitude(double Latitude) {
        this.Latitude = Latitude;
    }
    
}
