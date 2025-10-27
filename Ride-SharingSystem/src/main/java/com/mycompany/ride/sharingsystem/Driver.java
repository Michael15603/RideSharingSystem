/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem;
import com.mycompany.ride.sharingsystem.Observer.Observer;
import com.mycompany.ride.sharingsystem.Utils.NotificationUtils;

import com.mycompany.ride.sharingsystem.Utils.RideStatus;
/**
 *
 * @author Michael
 */
import java.util.ArrayList;
import java.util.UUID;
import java.util.logging.Logger;

public class Driver extends User implements Observer{
    
    private final String driverId;
    private Vehicle v;
    private boolean available;
    private Location currentLoc;
    private float D_rating;
    private Ride currentRide;
    
    private ArrayList<Ride> ridesTaken = new ArrayList<>(); ;
    
    
    public Driver (String name ,String telephone ,String nationalid , Vehicle v)
    {
        super(name , telephone , nationalid);
        this.v=v;
        this.available = true;
        this.D_rating = 0;
        this.currentRide=null;
        this.driverId=UUID.randomUUID().toString();
    } 
   
    public void AddRideToHistory(Ride e) { // called once the trip is completed
        this.ridesTaken.add(e);
    }
    
    public void AssignRide(Ride ride)
    {
        this.currentRide=ride;
        this.available=false;
    }
    public void clearRide()
    {
        if(this.currentRide==null) return; // guard
        this.available=true;
        AddRideToHistory(this.currentRide);
        this.currentRide=null;
    }
    
    
    @Override
    public void update(Object obj) {
        if (obj instanceof RideRequest) {
            RideRequest rq = (RideRequest) obj;
            System.out.println("Driver " + this.getName() + " notified of Ride Request: " + rq );
            // Here you can prompt driver to accept/reject the request
            
           
            RideMediator.getInstance().acceptRideRequest(this, rq);
        }
    }
     public boolean Accept()
     {
            return true;
     }
        
     
    
    
    
    
    

    public Ride getCurrentRide() {
        return currentRide;
    }
    public Location getCurrentLoc() {
        return currentLoc;
    }
    public boolean isAvailable() {
        return available;
    }
   
    public void setAvailable(boolean available) {
        this.available = available;
    }



    public void setCurrentRide(Ride currentRide) {
        this.currentRide = currentRide;
    }


    public void setCurrentLoc(Location currentLoc) {
        this.currentLoc = currentLoc;
    }
    
    @Override
    public String toString() {
        return "{Driver: " + super.getName() + " Vehicle: " + v + " D_rating=" + D_rating + '}';
    }
    
    
    
        /*
    public void StartRide() 
    {   // directly interact with the ride 
        //Simplicity	Having Driver call ride.startRide() directly avoids unnecessary overhead.
        //Mediator's primary role is in coordination/matching — not controlling every single operation in Ride lifecycle.
        if( currentRide== null)
        {
            System.out.println("No ride to start.");
            return;
        }
        
        
        try{
        currentRide.Start();
        System.out.println("Ride has been Started.");
        }catch (IllegalStateException e) { System.out.println("Error: " + e.getMessage());}   
    }
    
        
    public void CompleteRide()
    {
        if(currentRide== null)
        {
            System.out.println("No Active ride to Complete.");
            return;
        }
        
        
        try {
        currentRide.Finish();
        System.out.println("Ride has been Completed.");
         // the correct order -> finish -> add to history -> initialize the values 
        ridesTaken.add(currentRide);
        this.available=true;
        this.currentRide=null;
        } 
        catch (IllegalStateException e) {System.out.println("Error: " + e.getMessage());}
    }
 */
}
