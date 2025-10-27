/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem.Services;
import com.mycompany.ride.sharingsystem.Driver;
import com.mycompany.ride.sharingsystem.Fare.FareStrategy;
import com.mycompany.ride.sharingsystem.Fare.FareStrategyFactory;
import com.mycompany.ride.sharingsystem.Location;
import com.mycompany.ride.sharingsystem.Ride;
import com.mycompany.ride.sharingsystem.RideMediator;
import com.mycompany.ride.sharingsystem.RideRequest;
import com.mycompany.ride.sharingsystem.Rider;
import com.mycompany.ride.sharingsystem.Utils.RideStatus;
import com.mycompany.ride.sharingsystem.User;

/**
 *
 * @author Michael
 */
// IMPORTANT NOTES CONCERNING SERVICE LAYERS !
//The Service Layer should not be involved in mid-flow interactions between domain objects.
//Service Layer is for application-level business orchestration, not for runtime coordination (Mediator's job).

public class RideServiceLayer {
    
    private RideMediator mediator;
    
    public RideServiceLayer(RideMediator Md)
    {
        this.mediator = Md;
        // why doesn't rideserive itself create the mediator?
        // Dependency Injection (DI) Principle(tightly coupling) - Responsibility Separation (Single Responsibility Principle)
        // created in main class}
    }
    
    //Fare Selection Happens in Service Layer ( as Rider / Riderequest (Entity) shouldn’t care about business logic )
    public RideRequest createRideRequest(Rider rider, Location destination, String tripType) {
        
        RideRequest request = new RideRequest(rider, rider.getCurrentLoc(), destination);

        FareStrategy fareStrategy = FareStrategyFactory.GetFareStrategy(tripType);
        request.setSelectedFare(fareStrategy);
        
        mediator.handleRideRequest_DriverDecision(request);    
   //     Ride rd = mediator.handleRideRequest(request); // Pass to Mediator for driver assignment
   //if(rd != null) initateRide(rd);

        return request;
    }
    
    
    //   Design Principle Behind This Decision:
    //Mediator should coordinate entities when there's interaction complexity or cross-object dependencies.
    //But simple workflow steps after assignment (like start, complete ride) can be handled by the Service Layer directly.
    public void startRide(Driver d) 
    {   // directly interact with the ride 
        //Simplicity	Having Driver call ride.startRide() directly avoids unnecessary overhead.
        //Mediator's primary role is in coordination/matching — not controlling every single operation in Ride lifecycle.
        if( d.getCurrentRide() == null)
        {
            System.out.println("No ride to start.");
            return;
        }

        try{
            
        (d.getCurrentRide()).Start();//ride update
        
        System.out.println("Ride has been Started.");
        
        }catch (IllegalStateException e) { System.out.println("Error: " + e.getMessage());}   
    }
    
    
    
        public void completeRide(Driver d)
    {
        Ride ride = d.getCurrentRide();
        if( d.getCurrentRide() == null )     
        {
            System.out.println("No Active ride to Complete.");
            return;
        }
        
       try {

           ride.Finish(); 
           d.clearRide();
           ride.getRider().clearRide();
           
         
        System.out.println("Ride has been Completed.");
         // the correct order -> finish -> add to history -> initialize the values 
;
        }catch (IllegalStateException e) {System.out.println("Error: " + e.getMessage());}
    }
        
        
        
        public void cancelRequest(RideRequest rq)
    {
        if(rq.getStatus() != RideStatus.Requested )
        {
            throw new IllegalStateException("Cannot cancel ride. Ride has already started or completed.");
        }
        System.out.println("Request has been Cancelled.");
        rq.Cancel();
    }
        
        public void cancelRide(Ride R)
    {
       try{
        R.Cancel();
        
        }catch (IllegalStateException e) {System.out.println("Error: " + e.getMessage()); return;}
   
        R.getRider().clearRide();
        R.getDriver().clearRide();
        System.out.println("Ride has been Cancelled.");
    }
}
