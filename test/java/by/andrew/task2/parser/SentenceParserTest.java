package by.andrew.task2.parser;

import by.andrew.task2.component.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class SentenceParserTest {

  @Test
  void testSentenceParserSimpleSentence() {
    SentenceParser parser = new SentenceParser();

    Sentence sentence = (Sentence) parser.parse("Hello world.");
    assertNotNull(sentence);
    assertEquals("Hello world.", sentence.getText());
    assertEquals(TextComponentType.SENTENCE, sentence.getType());
    assertEquals(2, sentence.getChildren().size());
  }

  @Test
  void testSentenceParserWithQuestionMark() {
    SentenceParser parser = new SentenceParser();

    Sentence sentence = (Sentence) parser.parse("How are you?");
    assertNotNull(sentence);
    assertEquals("How are you?", sentence.getText());
    assertEquals(3, sentence.getChildren().size());
  }

  @Test
  void testSentenceParserWithExclamation() {
    SentenceParser parser = new SentenceParser();

    Sentence sentence = (Sentence) parser.parse("Hello!");
    assertNotNull(sentence);
    assertEquals("Hello!", sentence.getText());
    assertEquals(1, sentence.getChildren().size());
  }

  @Test
  void testSentenceParserMultipleWords() {
    SentenceParser parser = new SentenceParser();

    Sentence sentence = (Sentence) parser.parse("This is a test sentence.");
    assertNotNull(sentence);
    assertEquals("This is a test sentence.", sentence.getText());
    assertEquals(5, sentence.getChildren().size());
  }

  @Test
  void testSentenceParserWithoutEndingPunctuation() {
    SentenceParser parser = new SentenceParser();

    TextComponent result = parser.parse("Hello world");
    assertNull(result);
  }

  @Test
  void testSentenceParserEmptyInput() {
    SentenceParser parser = new SentenceParser();

    TextComponent result = parser.parse("");
    assertNull(result);
  }

  @Test
  void testSentenceParserNullInput() {
    SentenceParser parser = new SentenceParser();

    TextComponent result = parser.parse(null);
    assertNull(result);
  }

  @Test
  void testSentenceParserOnlyPunctuation() {
    SentenceParser parser = new SentenceParser();

    TextComponent result = parser.parse(".");
    assertNull(result);
  }

  @Test
  void testSentenceParserSingleWord() {
    SentenceParser parser = new SentenceParser();

    Sentence sentence = (Sentence) parser.parse("Hello.");
    assertNotNull(sentence);
    assertEquals("Hello.", sentence.getText());
    assertEquals(1, sentence.getChildren().size());
  }
}
