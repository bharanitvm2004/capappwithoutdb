package com.example.manager;

import java.util.*;

public class SeatManager {

    private static Map<String, List<String>> availableSeats = new HashMap<>();
    private static Map<String, Map<String,String>> bookedSeats = new HashMap<>();
    private static Map<String, Map<String,String>> confirmedSeats = new HashMap<>();

    static {

        initializeSlot("7:00");
        initializeSlot("7:30");
        initializeSlot("8:00");

        initializeSlot("5:30");
        initializeSlot("6:00");
        initializeSlot("6:30");
    }

    private static void initializeSlot(String slot){

        List<String> seats = new ArrayList<>();

        seats.add("1-W");
        seats.add("2");
        seats.add("3");
        seats.add("4-W");

        availableSeats.put(slot,seats);
        bookedSeats.put(slot,new HashMap<>());
        confirmedSeats.put(slot,new HashMap<>());
    }

    public static List<String> getAvailableSeats(String slot){
        return availableSeats.get(slot);
    }

    public static String bookSeat(String slot,String seat,String passenger){

        List<String> seats = availableSeats.get(slot);

        if(seats.contains(seat)){

            seats.remove(seat);
            bookedSeats.get(slot).put(seat,passenger);

            return "Seat Booked. Waiting for driver approval";
        }

        return "Seat not available";
    }

    public static Map<String,String> getRequests(String slot){
        return bookedSeats.get(slot);
    }

    public static String confirmSeat(String slot,String seat){

        String passenger = bookedSeats.get(slot).remove(seat);

        if(passenger != null){

            confirmedSeats.get(slot).put(seat,passenger);

            if(confirmedSeats.get(slot).size() == 4){
                return "Seat Confirmed\nCab Filled";
            }

            return "Seat Confirmed";
        }

        return "Seat not in booked list";
    }

    public static String rejectSeat(String slot,String seat){

        String passenger = bookedSeats.get(slot).remove(seat);

        if(passenger != null){

            availableSeats.get(slot).add(seat);
            return "Seat Rejected";
        }

        return "Seat not found";
    }
}