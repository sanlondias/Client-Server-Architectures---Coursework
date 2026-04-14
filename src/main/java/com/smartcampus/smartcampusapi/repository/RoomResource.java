/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartcampus.smartcampusapi.repository;

/**
 *
 * @author w1979546
 */
    @Path("/rooms") 
@Produces(MediaType.APPLICATION_JSON) 
@Consumes(MediaType.APPLICATION_JSON) 
public class RoomResource { 
 
    @GET 
    public Collection<Room> getAllRooms() { 
        return DataStore.rooms.values(); 
    } 
 
    @POST 
    public Response createRoom(Room room) { 
        DataStore.rooms.put(room.getId(), room); 
        return Response.status(Response.Status.CREATED).entity(room).build(); 
    } 
 
    @GET 
    @Path("/{id}") 
    public Room getRoom(@PathParam("id") String id) { 
        return DataStore.rooms.get(id); 
    } 
 
    @DELETE 
    @Path("/{id}") 
    public Response deleteRoom(@PathParam("id") String id) { 
 
        Room room = DataStore.rooms.get(id); 
 
        if (room == null) 
            return Response.status(404).build(); 
 
        if (!room.getSensorIds().isEmpty()) { 
            throw new RoomNotEmptyException("Room has sensors"); 
        } 
 
        DataStore.rooms.remove(id); 
        return Response.ok().build(); 
    } 
} 
}
