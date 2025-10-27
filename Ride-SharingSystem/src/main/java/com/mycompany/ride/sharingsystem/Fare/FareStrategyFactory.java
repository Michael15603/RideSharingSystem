/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem.Fare;
/**
 *
 * @author Michael
 */
public class FareStrategyFactory {
    
    public static FareStrategy GetFareStrategy(String type)
    {
        switch(type.toLowerCase())
        {
            case "saver" : return new Saver();
            case "comfort" : return new Comfort();
            case "luxury" : return new Luxury();
            default: throw new IllegalArgumentException("Invalid fare type selected.");
        }
    }
}
