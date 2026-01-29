package quiz;

public class Question {
	String question;
	String[] options;
	int correctAnswer;
	String category;
	String difficulty;

	public Question(String question, String[] options, int correctAnswer, String category, String difficulty) {
		this.question = question;
		this.options = options;
		this.correctAnswer = correctAnswer;
		this.category = category;
		this.difficulty = difficulty;
	}
}
