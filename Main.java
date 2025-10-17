import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {
    //  Hard coded # of guesses
    private static final int ROWS = 5;

    // 5 letters per word
    private static final int COLS = 5;

    // Grid of JLabels to represent the letters and their colors
    private static JLabel[][] grid = new JLabel[ROWS][COLS];
    private static int currentRow = 0;

    private static Words words = new Words();
    private static Answer answer = new Answer(words);

    private static JButton submitButton;
    private static JButton resetButton;
    private static JTextField input;

    public static void main(String[] args) {
        start();
    }

    public static void start() {
        JFrame frame = new JFrame("Wordle Simulation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        // Create grid panel
        JPanel gridPanel = new JPanel(new GridLayout(ROWS, COLS, 5, 5));
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                JLabel label = new JLabel("", SwingConstants.CENTER);
                label.setOpaque(true);
                label.setBackground(Color.decode("#d3d6da"));
                label.setFont(new Font("Arial", Font.BOLD, 26));
                label.setPreferredSize(new Dimension(60, 60));
                label.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                grid[r][c] = label;
                gridPanel.add(label);
            }
        }

        // Setup input panel
        JPanel inputPanel = new JPanel();
        input = new JTextField(10);
        submitButton = new JButton("Submit");
        resetButton = new JButton("Play Again");
        resetButton.setEnabled(false);

        inputPanel.add(input);
        inputPanel.add(submitButton);
        inputPanel.add(resetButton);

        // Action listeners
        submitButton.addActionListener(e -> handleGuess(frame));
        resetButton.addActionListener(e -> resetGame());

        frame.add(gridPanel, BorderLayout.CENTER);
        frame.add(inputPanel, BorderLayout.SOUTH);

        frame.pack();
        frame.setVisible(true);
    }

    // Handles a guess attempt
    private static void handleGuess(JFrame frame) {
        String guessText = input.getText().trim().toLowerCase();

        if (guessText.length() != COLS) {
            JOptionPane.showMessageDialog(frame, "Please enter a 5-letter word.");
            return;
        }
        if (!words.isValidWord(guessText)) {
            JOptionPane.showMessageDialog(frame, "Invalid word. Try again.");
            return;
        }

        if (currentRow < ROWS) {
            updateGridRow(guessText);
            currentRow++;
        }

        input.setText("");

        // Check if correct or out of tries
        if (guessText.equals(answer.getAnswer())) {
            JOptionPane.showMessageDialog(frame, "🎉 You guessed the word!");
            submitButton.setEnabled(false);
            resetButton.setEnabled(true);
        } else if (currentRow == ROWS) {
            JOptionPane.showMessageDialog(frame, "Out of tries! The word was: " + answer.getAnswer());
            submitButton.setEnabled(false);
            resetButton.setEnabled(true);
        }
    }

    // Create a correctness solution and update the grid row accordingly
    private static void updateGridRow(String guess) {
        Guess g = new Guess(answer, guess);
        String[] colors = g.getColorResults();

        for (int c = 0; c < COLS; c++) {
            grid[currentRow][c].setText(String.valueOf(Character.toUpperCase(guess.charAt(c))));
            switch (colors[c]) {
                case "green" -> grid[currentRow][c].setBackground(Color.decode("#6aaa64"));
                case "yellow" -> grid[currentRow][c].setBackground(Color.decode("#c9b458"));
                default -> grid[currentRow][c].setBackground(Color.decode("#787c7e"));
            }
        }
    }

    // Resets everything to start a new game
    private static void resetGame() {
        currentRow = 0;
        answer = new Answer(words);  // new random word
        submitButton.setEnabled(true);
        resetButton.setEnabled(false);
        input.setText("");

        // Clear all cells
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                JLabel cell = grid[r][c];
                cell.setText("");
                cell.setBackground(Color.decode("#d3d6da"));
            }
        }
    }
}
