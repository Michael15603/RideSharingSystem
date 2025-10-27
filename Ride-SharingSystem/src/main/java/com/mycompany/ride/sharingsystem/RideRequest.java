/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem;
import com.mycompany.ride.sharingsystem.Fare.FareStrategy;
import com.mycompany.ride.sharingsystem.Fare.FareStrategyFactory;
import java.time.LocalDateTime; 
import com.mycompany.ride.sharingsystem.Utils.RideStatus;

/**
 *
 * @author Michael
 */

public class RideRequest {
    
    private Rider rider;
    private Location pickupLocation;
    private Location dropoffLocation;
    private LocalDateTime requestedAt;
    private RideStatus status;
    
    private FareStrategy selectedFare; //
    
    
    public RideRequest(Rider rider, Location pickupLocation, Location dropoffLocation) {
    
        if (rider == null || pickupLocation == null || dropoffLocation == null) {
            throw new IllegalArgumentException("RideRequest requires non-null fields.");
        }
        
        this.rider = rider;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.requestedAt = LocalDateTime.now();
        this.status = RideStatus.Requested;
        
    }
    
     public void Cancel()
    {
        this.status=RideStatus.CANCELLED;
        rider.AddAllRequests(this);
    }
    
    
    
    
    public void setSelectedFare(FareStrategy selectedFare) {
        this.selectedFare = selectedFare;
    }

    public void setStatus(RideStatus status) {
        this.status = status;
    }
    
    

    public Rider getRider() {
        return rider;
    }

    public Location getPickupLocation() {
        return pickupLocation;
    }

    public FareStrategy getSelectedFare() {
        return selectedFare;
    }

    public Location getDropoffLocation() {
        return dropoffLocation;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }

    public RideStatus getStatus() {
        return status;
    }


    
    @Override
    public String toString() {
    return "RideRequest{" +
           "rider="  +
           ", pickup=" + pickupLocation +
           ", dropoff=" + dropoffLocation +
           ", status=" + status +
           '}';
}


}