package C08;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Random;

public class HashMapCounter {
	
	HashMap<Card, Integer> counts = new HashMap<>();
	TreeMap<Card, Integer> x = new TreeMap();
	
	public void addCard(Card c) {
		int curCount = 1;
		if (counts.containsKey(c)) {
			curCount = counts.get(c) + 1;
		}
		counts.put(c, curCount);
	}
	
	public void printCounts() {
		for (Card c : counts.keySet()) {
			System.out.println(c + " occurs " + counts.get(c) + " times.");
		}
	}
	
	public static void main(String[] args) {
		Card c1 = new Card(4, Card.DIAMONDS);
		Card c2 = new Card(Card.QUEEN, Card.HEARTS);
		Card c3 = new Card(Card.ACE, Card.SPADES);
		
		HashMapCounter hmc = new HashMapCounter();
		hmc.addCard(c3);
		hmc.addCard(c2);
		hmc.addCard(c3);
		hmc.addCard(c3);
		hmc.addCard(c1);
		hmc.addCard(c2);
		hmc.printCounts();
		
	}
	
}
