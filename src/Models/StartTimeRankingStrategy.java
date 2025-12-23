package Models;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;



public class StartTimeRankingStrategy implements RankingStrategy{
    @Override
    public void sort(List<TimeSlot> slots) {
        Collections.sort(slots, Comparator.comparingInt(TimeSlot::getStartTime));
    }
}
