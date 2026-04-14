/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartcampus.smartcampusapi.repository;

/**
 *
 * @author w1979546
 */
    public class SensorReadingResource { 
 
    private String sensorId; 
 
    public SensorReadingResource(String sensorId) { 
        this.sensorId = sensorId; 
    } 
 
    @GET 
    public List<SensorReading> getReadings() { 
        return DataStore.readings.getOrDefault(sensorId, new ArrayList<>()); 
    } 
 
    @POST 
    public Response addReading(SensorReading reading) { 
 
        Sensor sensor = DataStore.sensors.get(sensorId); 
 
        if (sensor.getStatus().equals("MAINTENANCE")) { 
            throw new SensorUnavailableException("Sensor offline"); 
        } 
 
        DataStore.readings 
                .computeIfAbsent(sensorId, k -> new ArrayList<>()) 
                .add(reading); 
 
        sensor.setCurrentValue(reading.getValue()); 
 
        return Response.status(Response.Status.CREATED).build(); 
    } 
} 

 
}
