package w2.bai3;

import java.util.Comparator;

public class CompareCard implements Comparator<Card> {
    @Override
    public int compare(Card o1, Card o2) {
        int suitCompare = o1.getSuit().compareTo(o2.getSuit());
        int rankCompare = o1.getRank() - o2.getRank();
        if (suitCompare == 0) {
            return rankCompare;
        }
        return suitCompare;
    }

}
