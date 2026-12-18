package BlackJack;

import java.util.*;

public class CardDeck {
	private static Stack<Card> deck;
	private static String[] Patterns = {"HEARTS", "SPADES", "DIAMONDS", "CLUBS"};
	private static int Card_count = 13;
	
	
	public CardDeck() {
		deck = this.newDeck();
		Collections.shuffle(deck);;
	}
	
	private Stack<Card> newDeck() {
		Stack<Card> deck = new Stack<Card>();
		for(String pattern : Patterns) {
			for(int i = 1; i <= Card_count; i++) {
				String number = "";
				int point = 0;
				
				switch(i) {
				case 1:
					number = "A";
					break;
				case 11:
					number = "J";
					break;
				case 12: 
					number = "Q";
					break;
				case 13:
					number = "K";
					break;
				default:
					number = Integer.toString(i);
					break;
				}
				if(i>=11) point = 10;
				else point = i;
				
				Card card = new Card(pattern, number, point);
				deck.add(card);
			}
		}
		return deck;
	}
	
	public static Card splitCard() {
		return deck.pop(); //스택의 맨 위의 요소를 제거하고 반환
	}
	
	public String CtoString() {
		StringBuilder SB = new StringBuilder();
		
		for(Card card : deck) {
			SB.append(card.toString());
			SB.append("\n");
		}
		return SB.toString();
	}
	
	public Stack<Card> getDeck() {
		return deck;
	}

}
