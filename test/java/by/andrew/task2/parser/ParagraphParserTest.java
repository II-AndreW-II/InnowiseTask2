package by.andrew.task2.parser;

import by.andrew.task2.component.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class ParagraphParserTest {

  @Test
  void testParagraphParserSingleSentence() {
    ParagraphParser parser = new ParagraphParser();

    Paragraph paragraph = (Paragraph) parser.parse("Hello world.");
    assertNotNull(paragraph);
    assertEquals("Hello world.", paragraph.getText());
    assertEquals(TextComponentType.PARAGRAPH, paragraph.getType());
    assertEquals(1, paragraph.getChildren().size());
  }

  @Test
  void testParagraphParserMultipleSentences() {
    ParagraphParser parser = new ParagraphParser();

    Paragraph paragraph = (Paragraph) parser.parse("Hello world. How are you?");
    assertNotNull(paragraph);
    assertEquals("Hello world. How are you?", paragraph.getText());
    assertEquals(2, paragraph.getChildren().size());
  }

  @Test
  void testParagraphParserMixedPunctuation() {
    ParagraphParser parser = new ParagraphParser();

    Paragraph paragraph = (Paragraph) parser.parse("Hello! How are you? Bye.");
    assertNotNull(paragraph);
    assertEquals("Hello! How are you? Bye.", paragraph.getText());
    assertEquals(3, paragraph.getChildren().size());
  }

  @Test
  void testParagraphParserWithNewlines() {
    ParagraphParser parser = new ParagraphParser();

    Paragraph paragraph = (Paragraph) parser.parse("Hello world.\nHow are you?");
    assertNotNull(paragraph);
    assertTrue(paragraph.getChildren().size() >= 1);
  }

  @Test
  void testParagraphParserEmptyInput() {
    ParagraphParser parser = new ParagraphParser();

    TextComponent result = parser.parse("");
    assertNull(result);
  }

  @Test
  void testParagraphParserWhitespaceOnly() {
    ParagraphParser parser = new ParagraphParser();

    TextComponent result = parser.parse("   \n\t  ");
    assertNull(result);
  }

  @Test
  void testParagraphParserNullInput() {
    ParagraphParser parser = new ParagraphParser();

    TextComponent result = parser.parse(null);
    assertNull(result);
  }

  @Test
  void testParagraphParserIncompleteSentence() {
    ParagraphParser parser = new ParagraphParser();

    TextComponent result = parser.parse("Hello world");
    assertNull(result);
  }

  @Test
  void testParagraphParserComplexParagraph() {
    ParagraphParser parser = new ParagraphParser();

    String input = "First sentence. Second sentence! Third sentence?";
    Paragraph paragraph = (Paragraph) parser.parse(input);
    assertNotNull(paragraph);
    assertEquals(3, paragraph.getChildren().size());
  }
}
