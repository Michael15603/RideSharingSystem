/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem;

/**
 *
 * @author Michael
 */
//Mediator Software Des.Pattern
//Mediator's primary role is in coordination/matching — not controlling every single operation in Ride lifecycle.

import com.mycompany.ride.sharingsystem.Utils.RideStatus;
import com.mycompany.ride.sharingsystem.Utils.Utils;
import com.mycompany.ride.sharingsystem.Observer.RideRequestSubject;
import java.util.ArrayList;

public class RideMediator {
    
    private ArrayList<Driver> availableDrivers = new ArrayList<>();
    private static RideMediator instance = null;
    
    private RideRequestSubject requestSubject = new RideRequestSubject();
    
    private RideMediator() {
        // private constructor to prevent external instantiation
    }

    public static RideMediator getInstance() {
        if (instance == null) {
            instance = new RideMediator();
        }
        return instance;
    }

    
    
    public void registerDriver(Driver D) // add new drivers to the arraylist
    {
        availableDrivers.add(D);
        requestSubject.addObserver(D); // add the driver to the observers list3
    }
    ///Flow1 // REALISTIC FLOW : driver receive the request and has the choice to accept or ignore
    public void handleRideRequest_DriverDecision(RideRequest rq)
    {
        requestSubject.notifyall(rq);
        
    }
       public void acceptRideRequest(Driver d , RideRequest rq)
    {
        if (rq.getStatus() != RideStatus.Requested) 
        {
            System.out.println("RideRequest already accepted or cancelled.");
            return;
        }
        rq.setStatus(RideStatus.ACCEPTED);
        Ride ride = new Ride(d, rq);
        d.AssignRide(ride);   //update current ride to driver
        (rq.getRider()).AssignRide(ride); // update current ride to rider
        
        System.out.println("Driver " + d.getName() + " accepted the ride.");
      
    }
    
 
    
    ///Flow2 // OLD FLOW : assign the nearest available driver
    public Ride handleRideRequest(RideRequest rq)  // request created
    {
        Driver nearestDriver = FindNearestDriver(rq.getPickupLocation());
        
        if(nearestDriver == null )
        {
            System.out.println("No drivers available at the moment , Please Wait .");
            return null;
        }
        
        Ride ride = new Ride(nearestDriver , rq);
        rq.setStatus(RideStatus.ONWAITING);
        nearestDriver.AssignRide(ride); // assigned trip to the driver "mediator"
        System.out.println("Ride assigned to driver: " + nearestDriver.toString());
        
        return ride;

    }
    
    public Driver FindNearestDriver(Location pickupLocation)
    {
         double Nearest = 1000;
         Driver D_nearest = null;
           for (Driver driver : availableDrivers) 
        {
                Location D_current = driver.getCurrentLoc();
                if(!driver.isAvailable()) continue;
                double CurrDif = Utils.calculateDistance(D_current , pickupLocation);
                if( CurrDif < Nearest)
                {
                    Nearest = CurrDif;
                    D_nearest = driver;
                }   
        }
        return D_nearest;
    }
    
    
}
