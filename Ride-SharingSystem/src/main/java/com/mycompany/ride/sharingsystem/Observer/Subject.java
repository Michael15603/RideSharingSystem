/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.ride.sharingsystem.Observer;
import com.mycompany.ride.sharingsystem.RideRequest;
/**
 *
 * @author Michael
 */
public interface Subject {
    void addObserver( Observer o);
    void removeObserver(Observer o);
    void notifyall (Object onj);
}
