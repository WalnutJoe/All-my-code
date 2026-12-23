package C03;

public class GreekException extends Exception {
	private char letter = '\u03B1';
	
	public GreekException(String message) {
		super(message);
	}
	public GreekException(String message, char letter) {
		super(message);
		this.letter = letter;
	}
	public char getLetter() {
		return letter;
	}
}
