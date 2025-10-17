class Guess {
    private String guess;
    private String answer;

    public Guess(Answer Answer, String Guess) {
        this.answer = Answer.getAnswer().toUpperCase();
        this.guess = Guess.toUpperCase();
    }

    // Used for Swing UI
    public String[] getColorResults() {
        String[] colors = new String[5];
        StringBuilder answerCopy = new StringBuilder(answer);

        // First pass: mark greens
        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == answer.charAt(i)) {
                colors[i] = "green";
                answerCopy.setCharAt(i, '0');
            }
        }

        // Second pass: yellows and grays
        for (int i = 0; i < 5; i++) {
            if (colors[i] == null) {
                char letter = guess.charAt(i);
                int index = answerCopy.indexOf(String.valueOf(letter));
                if (index != -1) {
                    colors[i] = "yellow";
                    answerCopy.setCharAt(index, '0');
                } else {
                    colors[i] = "gray";
                }
            }
        }

        return colors;
    }
}