/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem;

import java.time.LocalDate;
import java.time.Period;
/**
 *
 * @author Michael
 */
public abstract class User {
    
    private String name;
    private String telephone;
    private String nationalid;
    //private LocalDate BirthDate;
    private LocalDate CurrentDate_Created;
    private int age;
    //public abstract void cancelCurrentRide();
    
    
    User(String name ,String telephone ,String nationalid )
    {
        this.name =name;
        this.telephone=telephone;
        this.nationalid= nationalid;
 
        
      /*  if(year < 1900 || year > 2025
            ||month < 1 || month > 12
            ||day < 1 || day > 31 )
            throw new IllegalArgumentException("choose valid date"); */
            
     //   this.BirthDate = LocalDate.of(year, month, day);
        this.CurrentDate_Created = LocalDate.now();
      //  Period period = Period.between(BirthDate, CurrentDate_Created);
       // age= period.getYears();
        
    }

    public String getName() {
        return name;
    }

    public String getTelephone() {
        return telephone;
    }
    
    
}
