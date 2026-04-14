/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartcampus.smartcampusapi.exception;

/**
 *
 * @author w1979546
 */
public class GlobalExceptionMapper {
    @Provider 
public class GlobalExceptionMapper implements ExceptionMapper<Throwable> { 
 
    @Override 
    public Response toResponse(Throwable ex) { 
 
        return Response.status(500) 
                .entity(Map.of( 
                        "error", "Internal Server Error", 
                        "message", "Something went wrong" 
                )) 
                .build(); 
    } 
} 
}
