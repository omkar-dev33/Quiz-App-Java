package quiz;

import java.util.HashMap;
import java.util.Scanner;

public class QuizGame {

	Scanner sc = new Scanner(System.in);
	Player player = new Player();
	HashMap<String, Integer> categoryScore = new HashMap<>();
	Question[][][] questions;
	String currentDifficulty = "Easy";

	public QuizGame() {
		loadQuestions();
	}

	void loadQuestions() {
		questions = new Question[3][2][2];

		questions[0][0][0] = new Question("2 + 2 = ?", new String[] { "1", "2", "4", "5" }, 3, "Math", "Easy");

		questions[0][1][0] = new Question("Water formula?", new String[] { "H2O", "CO2", "NaCl", "O2" }, 1, "Science",
				"Easy");

		questions[1][0][0] = new Question("5 * 6 = ?", new String[] { "11", "30", "20", "15" }, 2, "Math", "Medium");

		questions[1][1][0] = new Question("Planet nearest sun?", new String[] { "Earth", "Mars", "Mercury", "Venus" },
				3, "Science", "Medium");

		questions[2][0][0] = new Question("12 * 12 = ?", new String[] { "124", "144", "132", "121" }, 2, "Math",
				"Hard");

		questions[2][1][0] = new Question("Gas used in respiration?", new String[] { "CO2", "O2", "N2", "H2" }, 2,
				"Science", "Hard");
	}

	public void startQuiz() {
		System.out.println("Select Category:");
		System.out.println("1. Math");
		System.out.println("2. Science");

		int ch = sc.nextInt();
		String category = (ch == 1) ? "Math" : "Science";

		long quizStart = System.currentTimeMillis();

		for (int i = 0; i < 3; i++) {
			Question q = getQuestion(category);
			askQuestion(q);
		}

		long quizEnd = System.currentTimeMillis();

		showSummary((quizEnd - quizStart) / 1000);
	}

	Question getQuestion(String category) {
		int d = currentDifficulty.equals("Easy") ? 0 : currentDifficulty.equals("Medium") ? 1 : 2;

		int c = category.equals("Math") ? 0 : 1;

		return questions[d][c][0];
	}

	void askQuestion(Question q) {
		try {
			System.out.println("\n" + q.question);
			for (int i = 0; i < 4; i++) {
				System.out.println((i + 1) + ". " + q.options[i]);
			}

			System.out.println("5. 50/50  6. Skip");

			long start = System.currentTimeMillis();
			int ans = sc.nextInt();
			long end = System.currentTimeMillis();

			if ((end - start) / 1000 < 2)
				throw new CheatException("Cheating detected!");

			if (ans == 5)
				use5050(q);
			else if (ans == 6)
				useSkip();
			else
				checkAnswer(ans, q);

			updateDifficulty();
			categoryScore.put(q.category, categoryScore.getOrDefault(q.category, 0) + player.score);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	void checkAnswer(int ans, Question q) {
		if (ans == q.correctAnswer) {
			System.out.println("Correct!");
			player.correct();
		} else {
			System.out.println("Wrong!");
			player.wrong();
		}
	}

	void use5050(Question q) throws LifelineException {
		if (player.used5050)
			throw new LifelineException("50/50 already used");

		player.used5050 = true;
		System.out.println("50/50 used (two options removed)");
	}

	void useSkip() throws LifelineException {
		if (player.usedSkip)
			throw new LifelineException("Skip already used");

		player.usedSkip = true;
		System.out.println("Question skipped");
	}

	void updateDifficulty() {
		if (player.streak >= 2)
			currentDifficulty = "Medium";
		if (player.streak >= 3)
			currentDifficulty = "Hard";
	}

	void showSummary(long time) {
		System.out.println("\nQUIZ SUMMARY");
		System.out.println("Score: " + player.score);
		System.out.println("Time Taken: " + time + " seconds");
		System.out.println("Category Performance: " + categoryScore);
	}
}
