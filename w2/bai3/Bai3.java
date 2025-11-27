package w2.bai3;

import java.util.ArrayList;
import java.util.Collections;

public class Bai3 {
    public static void main(String[] args) {
        final int[] rank = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};
        final String[] suit = {"spades", "clubs", "diamonds", "hearts"};

        ArrayList<Card> cards = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 13; j++) {
                cards.add(new Card(rank[j], suit[i]));
            }
        }

        Collections.shuffle(cards);
        System.out.println("Cards before sorted:");
        for (int i = 0; i < 52; i++) {
            System.out.println(cards.get(i));
        }

        System.out.println();

        Collections.sort(cards, new CompareCard());
        // Tương đương các câu lệnh này vì Card implements Comparable
        // Collections.sort(cards);
        // Sort.bubbleSort(cards);
        
        System.out.println("Cards after sorted:");
        for (int i = 0; i < 52; i++) {
            System.out.println(cards.get(i));
        }
    }
}
