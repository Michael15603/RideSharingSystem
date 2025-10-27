/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem;
import com.mycompany.ride.sharingsystem.Utils.RideStatus;
import java.util.UUID;
/**
 *
 * @author Michael
 */
import java.util.ArrayList;
public class Rider extends User {
    
    private final String riderId;
    private Location currentLoc;
    private float R_rating;
    private Ride currentRide;
    //private RideRequest currentRequest;
    
    private ArrayList <Ride> tripsHistory = new ArrayList<>(); ; // don't forget the "= new ArrayList<>();" initialization // don't forget the "= new ArrayList<>();" initialization 
    private ArrayList <RideRequest> allRequests = new ArrayList<>();; // compilation error null pointer
    
    public Rider(String name ,String telephone ,String nationalid )
    {
        super(name , telephone , nationalid);
        this.R_rating=0;
        this.riderId=UUID.randomUUID().toString();
    }
    
    
     public void AddRideToHistory(Ride e) { // called once the trip is completed
        this.tripsHistory.add(e);
    }

    public void AddAllRequests(RideRequest rq) {
        this.allRequests.add(rq);
    }
    
    
    public void AssignRide(Ride ride)
    {
        this.currentRide=ride;
 }
    public void clearRide()
    {
        if(this.currentRide==null) return; // guard
        AddRideToHistory(this.currentRide);
        this.currentRide=null;
    }
  

    public void setCurrentLoc(Location currentLoc) {
        this.currentLoc = currentLoc;
    }

    public Location getCurrentLoc() {
        return currentLoc;
    }
    

    
     
    /*
    public RideRequest request(Location destination , String tripType)
    {
        if (currentLoc == null) {
        throw new IllegalStateException("Current Loc !!");
        }
        //Let the Service Layer decide which FareStrategy to apply and pass it to RideRequest.
        // Responsibility Delegation
        
        //RideRequest request = new RideRequest(this, currentLoc, destination , tripType);
        RideRequest request = new RideRequest(this, currentLoc, destination); // ride request created 
        allRequests.add(request);
        
        return request; 
    }*/

    public Ride getCurrentRide() {
        return currentRide;
    }
}
