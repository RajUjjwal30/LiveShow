package Services;


    import Models.LiveShow;
    import Models.Organizer;
    import Models.RankingStrategy;
    import Models.TimeSlot;

    import java.util.*;

    public class ShowService {

        private Map<String, LiveShow> shows = new HashMap<>();
        private RankingStrategy rankingStrategy;

        public ShowService(RankingStrategy rankingStrategy) {
            this.rankingStrategy = rankingStrategy;
        }

        public void registerShow(String name, Organizer organizer,String genre) {
            shows.put(name, new LiveShow(name, organizer, genre));
            System.out.println(name + " show is registered !!");
        }

        public void onboardSlots(String showName, int start, int end, int capacity) {
            if (end - start != 1) {
                System.out.println("Sorry, show timings are of 1 hour only");
                return;
            }
            LiveShow show = shows.get(showName);
            show.getSlots().put(start, new TimeSlot(start, end, capacity));
        }

        public List<TimeSlot> getAvailableSlotsByGenre(String genre) {
            List<TimeSlot> result = new ArrayList<>();
            for (LiveShow show : shows.values()) {
                if (show.getGenre().equalsIgnoreCase(genre)) {
                    result.addAll(show.getSlots().values());
                }
            }
            rankingStrategy.sort(result);
            return result;
        }

        public LiveShow getShow(String name) {
            return shows.get(name);
        }
    }


