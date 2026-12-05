package com.example;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class AppData {
    public static final Map<String, User> USERS = new ConcurrentHashMap<>();
    public static final Map<Integer, List<Crop>> CROPS = new ConcurrentHashMap<>();

    static {
        USERS.put("farmer@example.com", new User(1, "Demo Farmer", "farmer@example.com", "farmer123", "Village"));
    }

    private static int nextUserId = 2;
    public static synchronized int nextUserId() { return nextUserId++; }

    public static class User {
        public final int id;
        public final String name, email, password, village;
        public User(int id, String name, String email, String password, String village) {
            this.id=id; this.name=name; this.email=email; this.password=password; this.village=village;
        }
    }

    public static class Crop {
        public final String name, season, acres, sowingDate, notes;
        public Crop(String name, String season, String acres, String sowingDate, String notes) {
            this.name=name; this.season=season; this.acres=acres; this.sowingDate=sowingDate; this.notes=notes;
        }
    }
}
