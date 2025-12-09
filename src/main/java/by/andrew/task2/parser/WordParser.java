package by.andrew.task2.parser;

import by.andrew.task2.component.Word;
import by.andrew.task2.component.TextComponent;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import java.util.regex.Pattern;

public class WordParser extends AbstractTextParser {
  private static final Logger logger = LogManager.getLogger(WordParser.class);
  private static final Pattern WORD_REGEX = Pattern.compile("^[a-zA-Z]+$");

  @Override
  protected boolean canParse(String text) {
    return text != null && WORD_REGEX.matcher(text.trim()).matches();
  }

  @Override
  protected Word parseComponent(String text) {
    Word word = new Word();
    for (char c : text.toCharArray()) {
      SymbolParser symbolParser = new SymbolParser();
      TextComponent symbol = symbolParser.parse(String.valueOf(c));
      if (symbol != null) {
        word.add(symbol);
      }
    }
    logger.debug("Parsed word: '{}'", text);
    return word;
  }
}
