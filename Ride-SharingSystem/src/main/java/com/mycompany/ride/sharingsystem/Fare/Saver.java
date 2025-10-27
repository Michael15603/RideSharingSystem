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
 public class Saver extends FareStrategy {
 
    public Saver()
    { this.baseFare=25.0; this.PerKM = 3.0; this.perMin = 0.3; }
   
    @Override
        public int Calculate(Location pickupLocation , Location dropoffLocation , long DurationInMinutes)
    {
        double distanceInKm = Utils.calculateDistance(pickupLocation, dropoffLocation);
        return (int)(baseFare + ((distanceInKm >=2 ?  distanceInKm : 0  )* PerKM) + (DurationInMinutes * perMin));
    }
}
