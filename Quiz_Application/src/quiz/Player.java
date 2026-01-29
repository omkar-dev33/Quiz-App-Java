package quiz;

public class Player {
	int score = 0;
	int streak = 0;
	boolean used5050 = false;
	boolean usedSkip = false;

	public void correct() {
		score++;
		streak++;
	}

	public void wrong() {
		streak = 0;
	}
}
