package by.andrew.task2.service.impl;

import by.andrew.task2.component.*;
import by.andrew.task2.service.TextProcessingService;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import java.util.*;

public class TextProcessingServiceImpl implements TextProcessingService {
  private static final Logger logger = LogManager.getLogger(TextProcessingServiceImpl.class);

  @Override
  public String findMaxSentencesWithSameWords(Text text) {
    logger.info("Executing Task 1: Find max sentences with same words");

    List<Sentence> sentences = collectAllSentences(text);

    Map<Set<String>, List<Sentence>> wordToSentences = new HashMap<>();

    for (Sentence sentence : sentences) {
      Set<String> wordsInSentence = extractWordsFromSentence(sentence);
      wordToSentences.computeIfAbsent(wordsInSentence, k -> new ArrayList<>()).add(sentence);
    }

    int maxCount = 0;
    Set<String> maxWords = null;

    for (Map.Entry<Set<String>, List<Sentence>> entry : wordToSentences.entrySet()) {
      if (entry.getValue().size() > maxCount) {
        maxCount = entry.getValue().size();
        maxWords = entry.getKey();
      }
    }

    String result = String.format("Maximum number of sentences with same words: %d%n", maxCount);
    if (maxWords != null && !maxWords.isEmpty()) {
      result += String.format("Words: %s%n", maxWords);
      result += "Sentences:\n";
      for (Sentence sentence : wordToSentences.get(maxWords)) {
        result += String.format("- %s%n", sentence.getText());
      }
    }

    logger.info("Task 1 completed. Max sentences with same words: {}", maxCount);
    return result;
  }

  @Override
  public String sortSentencesByLexemeCount(Text text) {
    logger.info("Executing Task 2: Sort sentences by lexeme count");

    List<SentenceInfo> sentenceInfos = new ArrayList<>();

    for (TextComponent paragraph : text.getChildren()) {
      for (TextComponent sentence : paragraph.getChildren()) {
        int lexemeCount = countLexemes((Sentence) sentence);
        sentenceInfos.add(new SentenceInfo((Sentence) sentence, lexemeCount));
      }
    }

    sentenceInfos.sort(Comparator.comparingInt(SentenceInfo::lexemeCount));

    StringBuilder result = new StringBuilder("Sentences sorted by lexeme count:\n");
    for (SentenceInfo info : sentenceInfos) {
      result.append(String.format("Lexemes: %d - %s%n", info.lexemeCount(), info.sentence().getText()));
    }

    logger.info("Task 2 completed. Sorted {} sentences", sentenceInfos.size());
    return result.toString();
  }

  @Override
  public String swapFirstLastLexemes(Text text) {
    logger.info("Executing Task 3: Swap first and last lexemes");

    StringBuilder result = new StringBuilder("Text with swapped first and last lexemes:\n");

    for (TextComponent paragraph : text.getChildren()) {
      for (TextComponent sentence : paragraph.getChildren()) {
        Sentence s = (Sentence) sentence;
        if (!s.getChildren().isEmpty()) {
          swapFirstAndLastLexemesInSentence(s);
        }
        result.append(s.getText()).append("\n");
      }
      result.append("\n");
    }

    logger.info("Task 3 completed");
    return result.toString();
  }

  private List<Sentence> collectAllSentences(Text text) {
    List<Sentence> sentences = new ArrayList<>();
    for (TextComponent paragraph : text.getChildren()) {
      for (TextComponent sentence : paragraph.getChildren()) {
        sentences.add((Sentence) sentence);
      }
    }
    return sentences;
  }

  private Set<String> extractWordsFromSentence(Sentence sentence) {
    Set<String> words = new HashSet<>();
    for (TextComponent lexeme : sentence.getChildren()) {
      for (TextComponent word : lexeme.getChildren()) {
        if (word instanceof Word) {
          words.add(word.getText().toLowerCase());
        }
      }
    }
    return words;
  }

  private int countLexemes(Sentence sentence) {
    return sentence.getChildren().size();
  }

  private void swapFirstAndLastLexemesInSentence(Sentence sentence) {
    List<TextComponent> lexemes = new ArrayList<>(sentence.getChildren());
    if (lexemes.size() >= 2) {
      TextComponent first = lexemes.get(0);
      TextComponent last = lexemes.get(lexemes.size() - 1);

      sentence.remove(first);
      sentence.remove(last);

      sentence.add(last);
      for (int i = 1; i < lexemes.size() - 1; i++) {
        sentence.add(lexemes.get(i));
      }
      sentence.add(first);
    }
  }

  private record SentenceInfo(Sentence sentence, int lexemeCount) {}
}
