package by.andrew.task2.parser;

import by.andrew.task2.component.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class SymbolParserTest {

  @Test
  void testSymbolParserValidInput() {
    SymbolParser parser = new SymbolParser();

    Symbol symbol = (Symbol) parser.parse("a");
    assertNotNull(symbol);
    assertEquals('a', symbol.getValue());
    assertEquals("a", symbol.getText());
    assertEquals(TextComponentType.SYMBOL, symbol.getType());
  }

  @Test
  void testSymbolParserInvalidInput() {
    SymbolParser parser = new SymbolParser();

    TextComponent result = parser.parse("ab");
    assertNull(result);
  }

  @Test
  void testSymbolParserEmptyInput() {
    SymbolParser parser = new SymbolParser();

    TextComponent result = parser.parse("");
    assertNull(result);
  }

  @Test
  void testSymbolParserWhitespaceInput() {
    SymbolParser parser = new SymbolParser();

    TextComponent result = parser.parse(" ");
    assertNotNull(result);
    assertEquals(' ', ((Symbol) result).getValue());
  }

  @Test
  void testSymbolParserSpecialCharacter() {
    SymbolParser parser = new SymbolParser();

    Symbol symbol = (Symbol) parser.parse("!");
    assertNotNull(symbol);
    assertEquals('!', symbol.getValue());
    assertEquals("!", symbol.getText());
  }
}
