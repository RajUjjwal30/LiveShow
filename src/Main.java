import Models.*;
import Services.BookingService;
import Services.ShowService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        RankingStrategy strategy = new StartTimeRankingStrategy();
        ShowService showService = new ShowService(strategy);
        BookingService bookingService = new BookingService();

        Organizer org = new Organizer("Org1");
        User userA = new User("Raj");

        showService.registerShow("TMKOC",  org,"Comedy");

        showService.onboardSlots("TMKOC", 9, 10, 3);
        showService.onboardSlots("TMKOC", 12, 13, 2);

        LiveShow show = showService.getShow("TMKOC");

        int bookingId = bookingService.book(userA, show, 9, 3);

        bookingService.cancel(bookingId);

        bookingId = bookingService.book(userA,show,9,3);
    }
}