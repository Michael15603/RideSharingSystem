/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem.Utils;

import com.mycompany.ride.sharingsystem.Location;

/**
 *
 * @author Michael
 */
// this class is for pure functions that don't belong to any specific class and used globally
// Helper class
public class Utils {
    
     public static double calculateDistance (Location L1 , Location L2)
    {
                double lat1 = Math.toRadians(L1.getLatitude());
                double lat2 = Math.toRadians(L2.getLatitude());
                double lon1 = Math.toRadians(L1.getLongitude());
                double lon2 = Math.toRadians(L2.getLongitude());
                double dLat = lat2 - lat1;
                double dLon = lon2 - lon1;
    
                double a = Math.pow(Math.sin(dLat / 2), 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.pow(Math.sin(dLon / 2), 2);

                 double c = 2 * Math.asin(Math.sqrt(a));

                return 6371*c; // distance in kilometers
    }
        
       
    public static int estimateDuration(double distance, double avgSpeed) {
        return (int)((distance / avgSpeed) * 60); // in minutes
    }
}
