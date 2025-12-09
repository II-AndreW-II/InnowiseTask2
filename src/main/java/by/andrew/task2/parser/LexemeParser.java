package by.andrew.task2.parser;

import by.andrew.task2.component.Lexeme;
import by.andrew.task2.component.TextComponent;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import java.util.regex.Pattern;

public class LexemeParser extends AbstractTextParser {
  private static final Logger logger = LogManager.getLogger(LexemeParser.class);
  private static final Pattern LEXEME_REGEX = Pattern.compile("^[a-zA-Z]+[.,!?;:]*$");

  @Override
  protected boolean canParse(String text) {
    return text != null && !text.trim().isEmpty() && LEXEME_REGEX.matcher(text.trim()).matches();
  }

  @Override
  protected Lexeme parseComponent(String text) {
    Lexeme lexeme = new Lexeme();

    String trimmed = text.trim();
    String wordPart = trimmed.replaceAll("[.,!?;:]+$", "");
    String punctuationPart = trimmed.substring(wordPart.length());

    if (!wordPart.isEmpty()) {
      WordParser wordParser = new WordParser();
      TextComponent word = wordParser.parse(wordPart);
      if (word != null) {
        lexeme.add(word);
      }
    }

    if (!punctuationPart.isEmpty()) {
      for (char c : punctuationPart.toCharArray()) {
        SymbolParser symbolParser = new SymbolParser();
        TextComponent symbol = symbolParser.parse(String.valueOf(c));
        if (symbol != null) {
          lexeme.add(symbol);
        }
      }
    }

    logger.debug("Parsed lexeme: '{}'", text);
    return lexeme;
  }
}
