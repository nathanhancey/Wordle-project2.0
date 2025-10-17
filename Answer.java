public class Answer {
    private String answer;

    public Answer(Words Words) {
        answer = Words.getRandomWord();
    }

    public String getAnswer() {
        return answer;
    }
}
