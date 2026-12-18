package BlackJack;

public class Rule {
	private static int MAX_NUMBER = 21;
	
	public boolean Bust(Player player, int sum) {
		String name = player.getName();
		if(sum>21) {
			System.out.println(name + " Bust!");
			return false;
		} else return true;
	}
	
	public void getWinner (int dealerSum, int gamerSum) {
		int dealer_gap = MAX_NUMBER - dealerSum;
		int gamer_gap = MAX_NUMBER - gamerSum;
		if(dealer_gap > gamer_gap) System.out.println("Gamer is a winner!");
		else if(dealer_gap == gamer_gap) System.out.println("This game is a draw");
		else System.out.println("Dealer is a winner!");
	}
}
