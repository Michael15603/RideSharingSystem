/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem.Observer;

import com.mycompany.ride.sharingsystem.Driver;
import java.util.ArrayList;

/**
 *
 * @author Michael
 */
public class RideSubject implements Subject {
    
   private ArrayList<Observer>  observers = new ArrayList(); //add driver to the list observers when he opens the application
   
    
   // private ArrayList<Observer>  DriversOnline_Observers = new ArrayList();
   @Override
   public void addObserver(Observer o)
   {
     
        observers.add(o);
   }
   @Override
    public void removeObserver(Observer o)
   {
       observers.remove(o);
   }
   @Override
   public void notifyall(Object obj)
   {
         for (Observer observer : observers) {
            observer.update(obj);
        }
       
   }
}
