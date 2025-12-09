package by.andrew.task2;

import by.andrew.task2.exception.TextProcessingException;
import by.andrew.task2.component.Text;
import by.andrew.task2.parser.TextParser;
import by.andrew.task2.reader.TextFileReader;
import by.andrew.task2.reader.impl.TextFileReaderImpl;
import by.andrew.task2.service.TextProcessingService;
import by.andrew.task2.service.impl.TextProcessingServiceImpl;
import by.andrew.task2.util.CharacterCounter;

public class TextProcessorApplication {
  private final TextFileReader textFileReader;
  private final TextProcessingService textProcessingService;
  private Text parsedText;

  public TextProcessorApplication() {
    this.textFileReader = new TextFileReaderImpl();
    this.textProcessingService = new TextProcessingServiceImpl();
  }

  public static void main(String[] args) {
    System.out.println("Starting Text Processor Application");
    TextProcessorApplication app = new TextProcessorApplication();
    app.run();
  }

  public void run() {
    System.out.println("=== Text Processor Application ===");

    String filePath = "data/example.txt";
    if (!loadTextFromFile(filePath)) {
      System.out.println("Failed to load text from: " + filePath);
      return;
    }

    displayTextInfo();

    executeAllTasks();
    System.out.println();

    displayOriginalText();
    System.out.println();
    displayCharacterCount();
  }

  private boolean loadTextFromFile(String filePath) {
    try {
      String fileContent = textFileReader.readFile(filePath);
      System.out.println("Loaded text from file: " + filePath);

      TextParser parser = new TextParser();
      parsedText = parser.parse(fileContent);

      System.out.println("Text parsed successfully");
      return true;

    } catch (TextProcessingException e) {
      System.out.println("Error reading file: " + filePath + ", " + e.getMessage());
      return false;
    }
  }

  private void displayTextInfo() {
    if (parsedText == null) return;

    System.out.println("\n=== Text Information ===");
    System.out.println("Text loaded and parsed successfully.");
    System.out.println("Character count: " + CharacterCounter.countCharacters(parsedText));
    System.out.println("Paragraphs: " + parsedText.getChildren().size());

    int totalSentences = 0;
    int totalLexemes = 0;

    for (var paragraph : parsedText.getChildren()) {
      totalSentences += paragraph.getChildren().size();
      for (var sentence : paragraph.getChildren()) {
        totalLexemes += sentence.getChildren().size();
      }
    }

    System.out.println("Total sentences: " + totalSentences);
    System.out.println("Total lexemes: " + totalLexemes);
    System.out.println();
  }

  private void executeAllTasks() {
    try {
      System.out.println("=== Task 1: Find max sentences with same words ===");
      String result1 = textProcessingService.findMaxSentencesWithSameWords(parsedText);
      System.out.println(result1);
      System.out.println("Task 1 executed successfully");
      System.out.println();

      System.out.println("=== Task 2: Sort sentences by lexeme count ===");
      String result2 = textProcessingService.sortSentencesByLexemeCount(parsedText);
      System.out.println(result2);
      System.out.println("Task 2 executed successfully");
      System.out.println();

      System.out.println("=== Task 3: Swap first and last lexemes ===");
      String result3 = textProcessingService.swapFirstLastLexemes(parsedText);
      System.out.println(result3);
      System.out.println("Task 3 executed successfully");
    } catch (Exception e) {
      System.out.println("Error executing tasks: " + e.getMessage());
    }
  }

  private void displayOriginalText() {
    System.out.println("=== Original Text ===");
    if (parsedText != null) {
      System.out.println(parsedText.getText());
    } else {
      System.out.println("No text loaded.");
    }
  }

  private void displayCharacterCount() {
    System.out.println("=== Character Count ===");
    if (parsedText != null) {
      int count = CharacterCounter.countCharacters(parsedText);
      System.out.println("Total characters: " + count);
    } else {
      System.out.println("No text loaded.");
    }
  }
}
