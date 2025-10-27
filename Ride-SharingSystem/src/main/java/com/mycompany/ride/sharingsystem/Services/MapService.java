/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ride.sharingsystem.Services;

/**
 *
 * @author Michael
 */
import java.util.*;
public class MapService {
    
    
    private static MapService instance;
    
    //private MapService<String, List<Edge>> adjList = new HashMap<>();
    
    
    
    public static MapService getInstance()
{
    // Check if an instance exists
    if (instance == null) {
        // If no instance exists, create one
        instance = new MapService();
    }
    // Return the existing instance
    return instance;
}
    
    private MapService()
    {
        
    }
}
