/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartcampus.smartcampusapi.exception;

/**
 *
 * @author w1979546
 */public class RoomNotEmptyException extends RuntimeException { 
    public RoomNotEmptyException(String message) { 
        super(message); 
    } 
} 

import jakarta.ws.rs.ext.*; 
import jakarta.ws.rs.core.*; 
import jakarta.ws.rs.*; 
 
@Provider 
public class RoomNotEmptyMapper implements ExceptionMapper<RoomNotEmptyException> { 
 
    @Override 
    public Response toResponse(RoomNotEmptyException ex) { 
 
        return Response.status(409) 
                .entity(Map.of( 
                        "error", "Room not empty", 
                        "message", ex.getMessage() 
                )) 
                .build(); 
    } 
} 

