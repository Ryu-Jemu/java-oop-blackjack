package BlackJack;

import java.util.*;

public class Dealer implements Player{
	private Stack<Card> deck;
	private static String NAME = "Dealer";
	
	public Dealer() {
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
		for(Card card : deck) {
			sum += card.getPoint();
		}
		return sum;
	}
	
	
	
	public void showCards() {
		StringBuilder SB = new StringBuilder();
		SB.append("Dealer's Card : ");
		for(int i = 0; i < deck.size(); i++) {
			Card card = deck.get(i);
			if(i==0) SB.append("( ? ) ");
			else {
				SB.append(card.toString());
				SB.append(" ");
			}
		}
		System.out.println(SB.toString());
	}
	public void showCards(String End) {
		StringBuilder SB = new StringBuilder();
		for(Card card : deck) SB.append(card.toString());
		System.out.println(SB.toString() + " Total : "  + this.getSum());
	}
	@Override
	public void printCards() {
		// TODO Auto-generated method stub
		
	}
	
}
