package BlackJack;

public class Card {
	private String pattern;
	private String number;
	private int point;
	
	public Card(String pattern, String number, int point) {
		this.pattern = pattern;
		this.number = number;
		this.point = point;
	}
	
	public String toString() {
		return ("(" + pattern + ", " + number + ")");
	}
	
	public String getPattern() {
		return pattern;
	}
	
	public String getNumber() {
		return number;
	}
	
	public int getPoint() {
		return point;
	}
	
	public void setPattern(String pattern) {
		this.pattern = pattern;
	}
	
	public void setNumber(String number) {
		this.number = number;
	}
	
	public void setPoint(int point) {
		this.point = point;
	}

}
