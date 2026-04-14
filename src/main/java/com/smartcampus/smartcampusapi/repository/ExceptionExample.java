/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartcampus.smartcampusapi.repository;

/**
 *
 * @author w1979546
 */
public class ExceptionExample {
    public class RoomNotEmptyException extends RuntimeException { 
    public RoomNotEmptyException(String msg) { 
        super(msg); 
    } 
} 

@Provider 
public class RoomNotEmptyMapper implements ExceptionMapper<RoomNotEmptyException> { 
 
    @Override 
    public Response toResponse(RoomNotEmptyException ex) { 
 
        Map<String, String> error = new HashMap<>(); 
        error.put("error", ex.getMessage()); 
 
        return Response.status(409).entity(error).build(); 
    } 
} 
}
