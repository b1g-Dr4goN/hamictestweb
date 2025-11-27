package w2.bai3;

public class Card implements Comparable<Card> {
    private int rank;
    private String suit;

    public Card(int rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public int getRank() {
        return this.rank;
    }

    public String getSuit() {
        return this.suit;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public void setSuit(String suit) {
        this.suit = suit;
    }

    @Override
    public String toString() {
        return "Card[rank = " + rank + ", suit = " + suit + "]";
    }

    @Override
    public int compareTo(Card other) {
        int suitCompare = this.getSuit().compareTo(other.getSuit());
        int rankCompare = this.getRank() - other.getRank();
        if (suitCompare == 0) {
            return rankCompare;
        }
        return suitCompare;
    }
}
