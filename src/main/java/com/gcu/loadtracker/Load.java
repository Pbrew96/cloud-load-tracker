package com.gcu.loadtracker;

public record Load(
        long id,
        String loadNumber,
        String origin,
        String destination,
        String status) {
}