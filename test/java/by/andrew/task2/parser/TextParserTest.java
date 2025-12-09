package by.andrew.task2.parser;

import by.andrew.task2.component.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class TextParserTest {

  @Test
  void testTextParserSingleParagraph() {
    TextParser parser = new TextParser();

    Text text = parser.parse("Hello world. How are you?");
    assertNotNull(text);
    assertEquals("Hello world. How are you?", text.getText());
    assertEquals(TextComponentType.TEXT, text.getType());
    assertEquals(1, text.getChildren().size());
  }

  @Test
  void testTextParserMultipleParagraphs() {
    TextParser parser = new TextParser();

    String input = "First paragraph.\n\nSecond paragraph!";
    Text text = parser.parse(input);
    assertNotNull(text);
    assertEquals(2, text.getChildren().size());
  }

  @Test
  void testTextParserEmptyInput() {
    TextParser parser = new TextParser();

    Text text = parser.parse("");
    assertNotNull(text);
    assertEquals(0, text.getChildren().size());
  }

  @Test
  void testTextParserWhitespaceOnly() {
    TextParser parser = new TextParser();

    Text text = parser.parse("   \n\t  \n  ");
    assertNotNull(text);
    assertEquals(0, text.getChildren().size());
  }

  @Test
  void testTextParserComplexText() {
    TextParser parser = new TextParser();

    String input = "Hello world. This is a test!\n\nHow are you? Fine, thanks.";
    Text text = parser.parse(input);
    assertNotNull(text);
    assertTrue(text.getChildren().size() >= 2);
  }

  @Test
  void testTextParserIncompleteSentences() {
    TextParser parser = new TextParser();

    String input = "Hello world\n\nHow are you";
    Text text = parser.parse(input);
    assertNotNull(text);
    assertEquals(0, text.getChildren().size());
  }

  @Test
  void testTextParserNullInput() {
    TextParser parser = new TextParser();

    assertThrows(NullPointerException.class, () -> parser.parse(null));
  }
}



