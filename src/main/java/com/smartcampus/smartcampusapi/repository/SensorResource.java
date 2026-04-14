/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartcampus.smartcampusapi.repository;

/**
 *
 * @author w1979546
 */
    @Path("/sensors") 
@Produces(MediaType.APPLICATION_JSON) 
@Consumes(MediaType.APPLICATION_JSON) 
public class SensorResource {
 
    @POST 
    public Response createSensor(Sensor sensor) { 
 
        if (!DataStore.rooms.containsKey(sensor.getRoomId())) { 
            throw new LinkedResourceNotFoundException("Room not found"); 
        } 
 
        DataStore.sensors.put(sensor.getId(), sensor); 
 
        DataStore.rooms.get(sensor.getRoomId()) 
                .getSensorIds().add(sensor.getId()); 
 
        return Response.status(Response.Status.CREATED).entity(sensor).build(); 
    } 
 
    @GET 
    public Collection<Sensor> getSensors(@QueryParam("type") String type) { 
 
        if (type == null) 
            return DataStore.sensors.values(); 
 
        return DataStore.sensors.values() 
                .stream() 
                .filter(s -> s.getType().equalsIgnoreCase(type)) 
                .toList(); 
    } 
 
    // SUB RESOURCE 
    @Path("/{id}/readings") 
    public SensorReadingResource getReadings(@PathParam("id") String id) { 
        return new SensorReadingResource(id); 
    } 
} 
    
}
