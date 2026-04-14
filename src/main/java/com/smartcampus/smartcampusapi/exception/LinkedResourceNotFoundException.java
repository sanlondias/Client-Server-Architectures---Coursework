/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartcampus.smartcampusapi.exception;

/**
 *
 * @author w1979546
 */
public class LinkedResourceNotFoundException extends RuntimeException { 
    public LinkedResourceNotFoundException(String msg) { 
        super(msg); 
    } 
} 

@Provider 
public class LinkedResourceMapper implements ExceptionMapper<LinkedResourceNotFoundException> { 
 
    @Override 
    public Response toResponse(LinkedResourceNotFoundException ex) { 
 
        return Response.status(422) 
                .entity(Map.of( 
                        "error", "Invalid reference", 
                        "message", ex.getMessage() 
                )) 
                .build(); 
    } 
} 
