/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem.Fare;

import com.mycompany.ride.sharingsystem.Location;
import com.mycompany.ride.sharingsystem.Utils.Utils;

/**
 *
 * @author Michael
 */
public abstract class FareStrategy {
    
    protected double baseFare;
    protected double PerKM;
    protected double perMin;
     
    public abstract int Calculate(Location pickupLocation , Location dropoffLocation , long DurationInMinutes);
}

