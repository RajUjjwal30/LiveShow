package Models;

import java.util.HashMap;
import java.util.Map;

public class LiveShow {
    private String name;
    private Organizer organizer;
    private String genre;

    Map<Integer,TimeSlot> slots = new HashMap<>();
    int totalTicketsBooked = 0;

    public LiveShow(String name, Organizer organizer, String genre) {
        this.name = name;
        this.organizer = organizer;
        this.genre = genre;
    }

    public String getName() {
        return name;
    }

    public Map<Integer, TimeSlot> getSlots() {
        return slots;
    }

    public String getGenre() {
        return genre;
    }

    //methods
    public void incrementTickets(int count){
        totalTicketsBooked += count;
    }

    public int getTotalTicketsBooked() {
        return totalTicketsBooked;
    }
}
