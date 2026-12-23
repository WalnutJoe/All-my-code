package C08;

import java.util.Stack;
public class Deck {

	Stack<Card> cards = new Stack<>();
	
	public void add(Card c) {
		cards.push(c);
	}
	
	public Card draw() {
		return cards.pop();
	}
	
	public void shuffle() {
		Card[] arr = new Card[cards.size()];
		int i = 0;
		while (cards.size() > 0) {
			arr[i++] = cards.pop();
		}
		for (int n = 0; n < arr.length; ++n) {
			int index = (int)(Math.random() * arr.length);
			Card temp = arr[index];
			arr[index] = arr[n];
			arr[n] = temp;
		}
		for (int n = 0; n < arr.length; ++n)
			cards.push(arr[n]);
	}
	
	public void buildStandardDeck() {
		for (int suit = 0; suit < 4; ++suit) {
			for (int face = 1; face < 14; ++face) {
				cards.push(new Card(face, suit));
			}
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 7;
		System.out.println("n is " + (++n));
		n = 7;
		System.out.println("n is " + (n++));
		System.out.println(n);
		
		System.out.println("Standard Deck");
		Deck deck = new Deck();
		deck.buildStandardDeck();
		for (int i = 0; i < 52; ++i) {
			System.out.println(deck.draw());
		}

		System.out.println("Shuffled Deck");
		deck.buildStandardDeck();
		deck.shuffle();
		for (int i = 0; i < 52; ++i) {
			System.out.println(deck.draw());
		}
		
	}

}
