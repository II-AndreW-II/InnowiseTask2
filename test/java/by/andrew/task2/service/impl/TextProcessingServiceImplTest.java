package by.andrew.task2.service.impl;

import by.andrew.task2.component.*;
import by.andrew.task2.parser.TextParser;
import by.andrew.task2.service.TextProcessingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class TextProcessingServiceImplTest {

  private Text sampleText;
  private TextParser parser;
  private TextProcessingService service;

  @BeforeEach
  void setUp() {
    parser = new TextParser();
    service = new TextProcessingServiceImpl();

    String input = "Hello world. How are you? Bye.";
    sampleText = parser.parse(input);
  }

  @Test
  void testFindMaxSentencesWithSameWords() {
    String result = service.findMaxSentencesWithSameWords(sampleText);
    assertNotNull(result);
    assertTrue(result.contains("Maximum number of sentences"));
  }

  @Test
  void testSortSentencesByLexemeCount() {
    String result = service.sortSentencesByLexemeCount(sampleText);
    assertNotNull(result);
    assertTrue(result.contains("Sentences sorted by lexeme count"));
  }

  @Test
  void testSwapFirstLastLexemes() {
    String result = service.swapFirstLastLexemes(sampleText);
    assertNotNull(result);
    assertTrue(result.contains("Text with swapped first and last lexemes"));
  }

  @Test
  void testSwapFirstLastLexemesWithTwoLexemes() {
    String input = "Hello world.";
    Text text = parser.parse(input);

    String result = service.swapFirstLastLexemes(text);

    assertTrue(result.contains("world Hello"));
  }

  @Test
  void testAllMethodsReturnNonEmptyResults() {
    String result1 = service.findMaxSentencesWithSameWords(sampleText);
    String result2 = service.sortSentencesByLexemeCount(sampleText);
    String result3 = service.swapFirstLastLexemes(sampleText);

    assertFalse(result1.isEmpty());
    assertFalse(result2.isEmpty());
    assertFalse(result3.isEmpty());
  }
}
