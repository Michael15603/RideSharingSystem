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
public class Comfort extends FareStrategy {
        public Comfort()
    { this.baseFare=35.0; this.PerKM = 4.5; this.perMin = 0.4; }
   
    @Override
        public int Calculate(Location pickupLocation , Location dropoffLocation , long DurationInMinutes)
    {
        double distanceInKm = Utils.calculateDistance(pickupLocation, dropoffLocation);
        return (int)(baseFare + ((distanceInKm >=2 ?  distanceInKm : 0  )* PerKM) + (DurationInMinutes * perMin));
    }
}
