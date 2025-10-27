/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem;
import com.mycompany.ride.sharingsystem.Fare.FareStrategy;
import java.time.LocalDateTime; 
import java.time.Duration;
import com.mycompany.ride.sharingsystem.Utils.RideStatus;

/**
 *
 * @author Michael
 */

public class Ride {
    
    private final Driver driver;
    private final Rider rider;
    
    private RideStatus status;
    private final LocalDateTime createdAt;
    
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private Duration duration;
    
    private final Location pickupLocation;
    private final Location dropoffLocation;
    
    private int EstimatedFare;
    private int Estimatedmins;
    
    
    private FareStrategy selectedFare;
    private double CalculatedFare = 0.0;
    
    public Ride( Driver D , RideRequest rq )
    {
        this.driver=D;
        this.rider = rq.getRider();
        this.createdAt= LocalDateTime.now();
        this.pickupLocation = rq.getPickupLocation();
        this.dropoffLocation = rq.getDropoffLocation();
        this.status=RideStatus.ONWAITING;
        this.selectedFare = rq.getSelectedFare();
    }
    public void Start()
    {
        if(this.status !=RideStatus.ONWAITING)
        {
        throw new IllegalStateException("Please Wait for the Customer ");
        }
        this.startedAt = LocalDateTime.now();
        this.status=RideStatus.ONGOING;
        
    }
    public void Cancel()
    {
        if(this.status !=RideStatus.ONWAITING )
        {
        throw new IllegalStateException(" Can't Cancel the Ride at the Moment");
        }
        this.status=RideStatus.CANCELLED;
        this.endedAt = LocalDateTime.now();
        this.CalculatedFare = 0;
   
    }
    public void Finish()
    {
        if(this.status !=RideStatus.ONGOING) {
            throw new IllegalStateException("Ride hasn't started yet.");
        }
        this.endedAt = LocalDateTime.now();
        this.duration =  Duration.between(startedAt, endedAt);
        this.status=RideStatus.COMPLETED;
        
        this.CalculatedFare=selectedFare.Calculate(pickupLocation, dropoffLocation, duration.toMinutes());
       
        ViewCheck();
        // simulator for history // it can be added through mediator but i chose this for simplicity
        // add to history or db 
        // fare calculation
    }
    private void ViewCheck()
    {
        System.out.println("Please pay " + (CalculatedFare) );
    }

    public RideStatus getStatus() {
        return status;
    }

    public void setStatus(RideStatus status) {
        this.status = status;
    }

    public Rider getRider() {
        return rider;
    }

    public Driver getDriver() {
        return driver;
    }
    
    
    
}

