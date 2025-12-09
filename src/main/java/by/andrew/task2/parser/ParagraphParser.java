package by.andrew.task2.parser;

import by.andrew.task2.component.Paragraph;
import by.andrew.task2.component.TextComponent;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class ParagraphParser extends AbstractTextParser {
  private static final Logger logger = LogManager.getLogger(ParagraphParser.class);

  @Override
  protected boolean canParse(String text) {
    return text != null && !text.trim().isEmpty();
  }

  @Override
  protected Paragraph parseComponent(String text) {
    Paragraph paragraph = new Paragraph();

    String[] sentenceStrings = text.split("(?<=[.?!])\\s*");

    for (String sentenceStr : sentenceStrings) {
      if (!sentenceStr.trim().isEmpty()) {
        SentenceParser sentenceParser = new SentenceParser();
        TextComponent sentence = sentenceParser.parse(sentenceStr.trim());
        if (sentence != null) {
          paragraph.add(sentence);
        }
      }
    }

    logger.debug("Parsed paragraph with {} sentences", paragraph.getChildren().size());
    return paragraph;
  }
}
