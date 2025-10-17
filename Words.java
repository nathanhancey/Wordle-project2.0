import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Words {

    private List<String> wordList = new ArrayList<>();
    private Random random = new Random();

    public Words() {
        loadWords();
    }

    // Initialize the word list from a file
    private void loadWords() {
        try (BufferedReader br = new BufferedReader(new FileReader("words.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim().toLowerCase();

                // Hard coded to only accept 5-letter words made of letters
                if (line.matches("[a-zA-Z]{5}")) {
                    wordList.add(line);

                    // For debugging purposes, print each valid word loaded
                    //System.out.println(line);
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading words: " + e.getMessage());
        }
    }    

    // Check to see if a word is valid
    public boolean isValidWord(String word) {
        return wordList.contains(word.toLowerCase());
    }

    // Get a random word from the list
    public String getRandomWord() {
        return wordList.get(random.nextInt(wordList.size()));
    }

    // Remove a word from the list (e.g., after it has been guessed)
    public void removeWord(String word) {
        wordList.remove(word.toLowerCase());
    }
}