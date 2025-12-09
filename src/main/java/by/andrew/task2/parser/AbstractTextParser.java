package by.andrew.task2.parser;

import by.andrew.task2.component.TextComponent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class AbstractTextParser {
  private static final Logger logger = LogManager.getLogger(AbstractTextParser.class);

  protected AbstractTextParser nextParser;
  
  public AbstractTextParser setNext(AbstractTextParser nextParser) {
    this.nextParser = nextParser;
    return nextParser;
  }

  public TextComponent parse(String text) {
    logger.debug("Parsing text with parser: {}", this.getClass().getSimpleName());

    if (canParse(text)) {
      return parseComponent(text);
    } else if (nextParser != null) {
      return nextParser.parse(text);
    } else {
      logger.warn("No parser could handle the text: {}", text);
      return null;
    }
  }

  protected abstract boolean canParse(String text);

  protected abstract TextComponent parseComponent(String text);
}
