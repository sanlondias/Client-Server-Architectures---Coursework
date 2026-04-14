/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartcampus.smartcampusapi.exception;

/**
 *
 * @author w1979546
 */
public class SensorUnavailableException extends RuntimeException { 
    public SensorUnavailableException(String msg) { 
        super(msg); 
    } 
} 

@Provider 
public class SensorUnavailableMapper implements ExceptionMapper<SensorUnavailableException> { 
 
    @Override 
    public Response toResponse(SensorUnavailableException ex) { 
 
        return Response.status(403) 
                .entity(Map.of( 
                        "error", "Sensor unavailable", 
                        "message", ex.getMessage() 
                )) 
                .build(); 
    } 
} 