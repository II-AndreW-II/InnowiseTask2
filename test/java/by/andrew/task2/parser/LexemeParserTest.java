package by.andrew.task2.parser;

import by.andrew.task2.component.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class LexemeParserTest {

  @Test
  void testLexemeParserWordOnly() {
    LexemeParser parser = new LexemeParser();

    Lexeme lexeme = (Lexeme) parser.parse("Hello");
    assertNotNull(lexeme);
    assertEquals("Hello", lexeme.getText());
    assertEquals(TextComponentType.LEXEME, lexeme.getType());
    assertEquals(1, lexeme.getChildren().size());
  }

  @Test
  void testLexemeParserWordWithPunctuation() {
    LexemeParser parser = new LexemeParser();

    Lexeme lexeme = (Lexeme) parser.parse("Hello!");
    assertNotNull(lexeme);
    assertEquals("Hello!", lexeme.getText());
    assertEquals(2, lexeme.getChildren().size());
  }

  @Test
  void testLexemeParserWordWithMultiplePunctuation() {
    LexemeParser parser = new LexemeParser();

    Lexeme lexeme = (Lexeme) parser.parse("Hello!!!");
    assertNotNull(lexeme);
    assertEquals("Hello!!!", lexeme.getText());
    assertEquals(4, lexeme.getChildren().size());
  }

  @Test
  void testLexemeParserPunctuationOnly() {
    LexemeParser parser = new LexemeParser();

    TextComponent result = parser.parse("!");
    assertNull(result);
  }

  @Test
  void testLexemeParserInvalidInput() {
    LexemeParser parser = new LexemeParser();

    TextComponent result = parser.parse("Hello123");
    assertNull(result);
  }

  @Test
  void testLexemeParserEmptyInput() {
    LexemeParser parser = new LexemeParser();

    TextComponent result = parser.parse("");
    assertNull(result);
  }

  @Test
  void testLexemeParserWhitespaceOnly() {
    LexemeParser parser = new LexemeParser();

    TextComponent result = parser.parse("   ");
    assertNull(result);
  }

  @Test
  void testLexemeParserNullInput() {
    LexemeParser parser = new LexemeParser();

    TextComponent result = parser.parse(null);
    assertNull(result);
  }

  @Test
  void testLexemeParserWordWithComma() {
    LexemeParser parser = new LexemeParser();

    Lexeme lexeme = (Lexeme) parser.parse("Hello,");
    assertNotNull(lexeme);
    assertEquals("Hello,", lexeme.getText());
    assertEquals(2, lexeme.getChildren().size());
  }
}
