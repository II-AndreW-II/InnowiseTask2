package by.andrew.task2.parser;

import by.andrew.task2.component.Symbol;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class SymbolParser extends AbstractTextParser {
  private static final Logger logger = LogManager.getLogger(SymbolParser.class);

  @Override
  protected boolean canParse(String text) {
    return text != null && text.length() == 1;
  }

  @Override
  protected Symbol parseComponent(String text) {
    char symbol = text.charAt(0);
    logger.debug("Parsed symbol: '{}'", symbol);
    return new Symbol(symbol);
  }
}
