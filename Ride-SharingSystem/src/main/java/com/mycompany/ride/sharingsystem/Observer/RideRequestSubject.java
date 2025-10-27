/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem.Observer;
import java.util.ArrayList;
import com.mycompany.ride.sharingsystem.Driver;
import com.mycompany.ride.sharingsystem.RideRequest;
import com.mycompany.ride.sharingsystem.Utils.Utils;
/**
 *
 * @author Michael
 */
public class RideRequestSubject implements Subject{
    
    private ArrayList<Observer>  observers = new ArrayList(); //add driver to the list observers when he opens the application
    private static final double proximity_dist= 5.0; 
    
   // private ArrayList<Observer>  DriversOnline_Observers = new ArrayList();
   @Override
   public void addObserver(Observer o)
   {
      if (o instanceof Driver) {
        observers.add(o);
    } else {
        throw new IllegalArgumentException("Only Driver Observers can subscribe to RideRequestNotifier.");
    }
   }
   @Override
    public void removeObserver(Observer o)
   {
       observers.remove(o);
   }
   @Override
   public void notifyall(Object obj)
   {
         if (!(obj instanceof RideRequest)) return;
         RideRequest rq = (RideRequest) obj ;
         for (Observer observer : observers) {
             
            // proximity based distance
            Driver d1 = (Driver) observer;
       
            double distance =  Utils.calculateDistance( d1.getCurrentLoc() , rq.getPickupLocation());
            if(distance <= proximity_dist && d1.isAvailable())
            {
                observer.update(obj);
            }
            }
        }
       
}
