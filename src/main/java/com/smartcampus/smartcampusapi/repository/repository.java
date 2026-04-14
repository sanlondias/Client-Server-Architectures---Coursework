package repository;

import model.Room;
import model.Sensor;

import java.util.*;

public class DataStore {
    public static Map<String, Room> rooms = new HashMap<>();
    public static Map<String, Sensor> sensors = new HashMap<>();
    public static Map<String, List> readings = new HashMap<>();
}