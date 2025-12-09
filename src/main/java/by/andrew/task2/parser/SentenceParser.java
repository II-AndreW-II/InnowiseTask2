package by.andrew.task2.parser;

import by.andrew.task2.component.Sentence;
import by.andrew.task2.component.TextComponent;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import java.util.regex.Pattern;

public class SentenceParser extends AbstractTextParser {
  private static final Logger logger = LogManager.getLogger(SentenceParser.class);
  private static final Pattern SENTENCE_REGEX = Pattern.compile(".*[.?!]$");

  @Override
  protected boolean canParse(String text) {
    return text != null && SENTENCE_REGEX.matcher(text.trim()).matches();
  }

  @Override
  protected Sentence parseComponent(String text) {
    Sentence sentence = new Sentence();

    String[] lexemeStrings = text.trim().split("\\s+");

    for (String lexemeStr : lexemeStrings) {
      if (!lexemeStr.isEmpty()) {
        LexemeParser lexemeParser = new LexemeParser();
        TextComponent lexeme = lexemeParser.parse(lexemeStr);
        if (lexeme != null) {
          sentence.add(lexeme);
        }
      }
    }

    logger.debug("Parsed sentence with {} lexemes: '{}'", sentence.getChildren().size(), text);
    return sentence;
  }
}
