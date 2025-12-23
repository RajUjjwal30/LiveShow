package Models;

public class Booking {
    private int id;
    private User user;
    private LiveShow show;
    private int startTime;
    private int persons;

    public Booking(int id, User user, LiveShow show, int startTime, int persons) {
        this.id = id;
        this.user = user;
        this.show = show;
        this.startTime = startTime;
        this.persons = persons;
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public LiveShow getShow() {
        return show;
    }

    public int getStartTime() {
        return startTime;
    }

    public int getPersons() {
        return persons;
    }
}
