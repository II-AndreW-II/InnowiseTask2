package by.andrew.task2.parser;

import by.andrew.task2.component.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class WordParserTest {

  @Test
  void testWordParserValidInput() {
    WordParser parser = new WordParser();

    Word word = (Word) parser.parse("Hello");
    assertNotNull(word);
    assertEquals("Hello", word.getText());
    assertEquals(TextComponentType.WORD, word.getType());
    assertEquals(5, word.getChildren().size());
  }

  @Test
  void testWordParserSingleLetter() {
    WordParser parser = new WordParser();

    Word word = (Word) parser.parse("a");
    assertNotNull(word);
    assertEquals("a", word.getText());
    assertEquals(1, word.getChildren().size());
  }

  @Test
  void testWordParserInvalidInput() {
    WordParser parser = new WordParser();

    TextComponent result = parser.parse("Hello123");
    assertNull(result);
  }

  @Test
  void testWordParserWithNumbers() {
    WordParser parser = new WordParser();

    TextComponent result = parser.parse("123");
    assertNull(result);
  }

  @Test
  void testWordParserWithSpaces() {
    WordParser parser = new WordParser();

    TextComponent result = parser.parse("Hello World");
    assertNull(result);
  }

  @Test
  void testWordParserEmptyInput() {
    WordParser parser = new WordParser();

    TextComponent result = parser.parse("");
    assertNull(result);
  }

  @Test
  void testWordParserNullInput() {
    WordParser parser = new WordParser();

    TextComponent result = parser.parse(null);
    assertNull(result);
  }

  @Test
  void testWordParserMixedCase() {
    WordParser parser = new WordParser();

    Word word = (Word) parser.parse("HeLLo");
    assertNotNull(word);
    assertEquals("HeLLo", word.getText());
    assertEquals(5, word.getChildren().size());
  }
}
