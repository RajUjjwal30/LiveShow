package Models;

import java.util.LinkedList;
import java.util.Queue;

public class TimeSlot {
    private int startTime;
    private int endTime;
    private int capacity;
    private Queue<Booking> waitlist = new LinkedList<>();

    public TimeSlot(int startTime, int endTime, int capacity) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.capacity = capacity;

    }

    public int getStartTime() {
        return startTime;
    }


    public int getCapacity() {
        return capacity;
    }

    public Queue<Booking> getWaitlist() {
        return waitlist;
    }
    //methods
    public boolean canBook(int persons){
        return capacity >= persons;
    }
    public void book(int persons){
        capacity -= persons;
    }
    public void cancel(int persons){
        capacity += persons;
    }
}
