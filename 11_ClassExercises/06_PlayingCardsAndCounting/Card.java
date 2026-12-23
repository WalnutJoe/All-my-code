package C08;

public class Card {
//public class Card implements C {
	public final static int ACE = 1;
	public final static int TWO = 2;
	public final static int THREE = 3;
	public final static int FOUR = 4;
	public final static int FIVE = 5;
	public final static int SIX = 6;
	public final static int SEVEN = 7;
	public final static int EIGHT = 8;
	public final static int NINE = 9;
	public final static int TEN = 10;
	public final static int JACK = 11;
	public final static int QUEEN = 12;
	public final static int KING = 13;
	public final static String SHORTFACE = "?A23456789TJQK";
	
	public final static int CLUBS = 0;
	public final static int DIAMONDS = 1;
	public final static int HEARTS = 2;
	public final static int SPADES = 3;

	public final static String SHORTSUIT = "♣◆❤♠";
	
	// instance variables
	protected int suit;
	protected int face;
	
	// constructor
	public Card(int face, int suit) {
		this.face = face;
		this.suit = suit;
	}
	
//	@Override
//	public int compare(Card o1, Card o2) {
//		
//	}
	
	@Override
	public String toString() {
		return SHORTFACE.charAt(face)+""+SHORTSUIT.charAt(suit);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Card c = new Card(5, DIAMONDS);
		System.out.println(c);
	}

}
