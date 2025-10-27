/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ride.sharingsystem;

import com.mycompany.ride.sharingsystem.Services.RideServiceLayer;

/**
 *
 * @author Michael
 */
public class RideSharingSystem {

    public static void main(String[] args) {
        
        System.out.println("Hello World!");
        Vehicle v1 = new Vehicle ("rog" , "Toyota" , "Corolla 2003" , "Blue" );
       
        Driver d1 = new Driver("besa" , "01287036430" , "egyptian" , v1);
        Rider r1 = new Rider("Kashwa" , "01020862548" , "egyptian");
        
        RideMediator mediator = RideMediator.getInstance();
        mediator.registerDriver(d1);
        
        RideServiceLayer SL = new RideServiceLayer(mediator);
        
        Driver d2 = new Driver("mkmk" , "01287036430" , "egyptian" , v1);
        mediator.registerDriver(d2);
        
        Location dest = new Location(31.084491, 31.326799);
        d1.setCurrentLoc(new Location(30.082590, 31.344511));
        d2.setCurrentLoc(new Location(30.082590, 31.344511));
        r1.setCurrentLoc(new Location(30.082590, 31.344511));
        //d1.setAvailable(false);
        RideRequest rq1 = SL.createRideRequest(r1, dest, "saver"); // once created -> service layer will call mediator handling function
        //request->ride -> handle to driver - > start -> finish
        SL.startRide(d1);
        SL.cancelRide(d1.getCurrentRide());
        //SL.completeRide(d2);
        SL.completeRide(d1);
        
    }
}
