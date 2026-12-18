package BlackJack;

import java.util.*;

public class BlackJack {
	public void Start_game() {
		System.out.println("============BLACK JACK============");
		
		Dealer dealer = new Dealer();
		Gamer gamer = new Gamer();
		Rule rule = new Rule();
		CardDeck cardDeck = new CardDeck();
		
		initial_set(cardDeck, gamer, dealer);
		Play_game(cardDeck, gamer, dealer, rule);

	}
	
	private void Play_game(CardDeck cardDeck, Gamer gamer, Dealer dealer, Rule rule) {
		while (true) {
			System.out.println("\n=============Let's start!=============\n");
			Scanner scanner = new Scanner(System.in);
			System.out.println("1. Hit   2. Stand   3. Double   4.Quit");
			int answer = scanner.nextInt();
		
			if(answer==1) {
				Card card = CardDeck.splitCard();
				gamer.getCard(card);
				dealer.showCards();
				gamer.showCards();
				
				if(rule.Bust(gamer, gamer.getSum())) {
					break;
				}
			} else if(answer==2) {
				dealer.showCards("End");
				gamer.showCards();
			} else if (answer==3) {
				
			} else {
				System.out.println("============Quit the game============");
				break;
			}
			System.out.println("===============The End===============");
		}
	}
	
	private static int First_card = 2;
	private void initial_set(CardDeck cardDeck, Gamer gamer, Dealer dealer) {
		for(int i = 0; i < First_card; i++) {
			Card card = cardDeck.splitCard();
			gamer.getCard(card);
			
			Card card_2 = cardDeck.splitCard();
			dealer.getCard(card_2);
		}
		dealer.showCards();
		gamer.showCards();
	}
}
