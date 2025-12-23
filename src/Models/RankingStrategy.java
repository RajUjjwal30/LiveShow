package Models;

import java.util.List;

public interface RankingStrategy {
    void sort(List<TimeSlot> slots);
}
