package by.andrew.task2.parser;

import by.andrew.task2.component.Text;
import by.andrew.task2.component.TextComponent;

public class TextParser {
  private final AbstractTextParser parserChain;

  public TextParser() {
    this.parserChain = createParserChain();
  }

  private AbstractTextParser createParserChain() {

    ParagraphParser paragraphParser = new ParagraphParser();
    SentenceParser sentenceParser = new SentenceParser();
    LexemeParser lexemeParser = new LexemeParser();
    WordParser wordParser = new WordParser();
    SymbolParser symbolParser = new SymbolParser();

    paragraphParser.setNext(sentenceParser)
            .setNext(lexemeParser)
            .setNext(wordParser)
            .setNext(symbolParser);

    return paragraphParser;
  }
  
  public Text parse(String text) {
    Text result = new Text();

    String[] paragraphStrings = text.split("\\n\\s*\\n|\\n");

    for (String paragraphStr : paragraphStrings) {
      if (!paragraphStr.trim().isEmpty()) {
        TextComponent paragraph = parserChain.parse(paragraphStr.trim());
        if (paragraph != null) {
          result.add(paragraph);
        }
      }
    }

    return result;
  }
}
