package Services;

import Models.Booking;
import Models.LiveShow;
import Models.TimeSlot;
import Models.User;

import java.util.*;

public class BookingService {

    private Map<Integer, Booking> bookings = new HashMap<>();
    private int bookingIdCounter = 1;

    public int book(User user, LiveShow show, int startTime, int persons) {
        TimeSlot slot = show.getSlots().get(startTime);

        if (!slot.canBook(persons)) {
            slot.getWaitlist().add(
                    new Booking(-1, user, show, startTime, persons)
            );
            System.out.println("Added to waitlist");
            return -1;
        }

        slot.book(persons);
        show.incrementTickets(persons);

        Booking booking = new Booking(
                bookingIdCounter++, user, show, startTime, persons
        );
        bookings.put(booking.getId(), booking);

        System.out.println("Booked. Booking id: " + booking.getId());
        return booking.getId();
    }

    public void cancel(int bookingId) {
        Booking booking = bookings.remove(bookingId);
        if (booking == null) return;

        TimeSlot slot = booking.getShow()
                .getSlots()
                .get(booking.getStartTime());

        slot.cancel(booking.getPersons());

        if (!slot.getWaitlist().isEmpty()) {
            Booking next = slot.getWaitlist().poll();
            book(next.getUser(), next.getShow(),
                    next.getStartTime(), next.getPersons());
        }

        System.out.println("Booking Cancelled");
    }
}

