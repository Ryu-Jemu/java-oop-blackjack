package BlackJack;

import java.util.*; 

public class Gamer implements Player {
	private Stack<Card> deck;
	private static String NAME = "GAMER";
	
	public Gamer() {
		deck = new Stack<Card>();
	}
	public String getName() {
		return NAME;
	}
	public void getCard(Card card) {
		this.deck.add(card);
	}
	public int getSum() {
		int sum = 0;
		for(Card card : deck) sum+= card.getPoint();
		return sum;
	}
	public void showCards() {
		StringBuilder SB = new StringBuilder();
		SB.append("Gamer's Card : ");
		for(Card card : deck) {
			SB.append(card.toString());
			SB.append(" ");;
		}
		System.out.println(SB.toString() + " Total : " + this.getSum());
	}
	@Override
	public void printCards() {
		// TODO Auto-generated method stub
		
	}
}
