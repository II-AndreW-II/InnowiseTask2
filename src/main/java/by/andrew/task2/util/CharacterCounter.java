package by.andrew.task2.util;

import by.andrew.task2.component.*;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class CharacterCounter {
  private static final Logger logger = LogManager.getLogger(CharacterCounter.class);

  public static int countCharacters(Text text) {
    CharacterCounterVisitor visitor = new CharacterCounterVisitor();
    text.accept(visitor);
    int count = visitor.getCharacterCount();
    logger.info("Counted {} characters in text", count);
    return count;
  }

  private static class CharacterCounterVisitor implements TextVisitor {
    private int characterCount = 0;

    @Override
    public void visitText(Text text) {
      for (TextComponent child : text.getChildren()) {
        child.accept(this);
      }
    }

    @Override
    public void visitParagraph(Paragraph paragraph) {
      for (TextComponent child : paragraph.getChildren()) {
        child.accept(this);
      }
    }

    @Override
    public void visitSentence(Sentence sentence) {
      for (TextComponent child : sentence.getChildren()) {
        child.accept(this);
      }
    }

    @Override
    public void visitLexeme(Lexeme lexeme) {
      for (TextComponent child : lexeme.getChildren()) {
        child.accept(this);
      }
    }

    @Override
    public void visitWord(Word word) {
      for (TextComponent child : word.getChildren()) {
        child.accept(this);
      }
    }

    @Override
    public void visitSymbol(Symbol symbol) {
      characterCount++;
    }

    public int getCharacterCount() {
      return characterCount;
    }
  }
}

