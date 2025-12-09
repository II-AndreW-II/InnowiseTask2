package by.andrew.task2.component;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class TextModelTest {

  @Test
  void testSymbolCreation() {
    Symbol symbol = new Symbol('a');
    assertEquals('a', symbol.getValue());
    assertEquals("a", symbol.getText());
    assertEquals(TextComponentType.SYMBOL, symbol.getType());
  }

  @Test
  void testSymbolIsLeafComponent() {
    Symbol symbol = new Symbol('a');
    assertThrows(UnsupportedOperationException.class, () -> symbol.add(null));
    assertThrows(UnsupportedOperationException.class, () -> symbol.remove(null));
  }

  @Test
  void testWordCreation() {
    Word word = new Word();
    word.add(new Symbol('H'));
    word.add(new Symbol('e'));
    word.add(new Symbol('l'));
    word.add(new Symbol('l'));
    word.add(new Symbol('o'));

    assertEquals("Hello", word.getText());
    assertEquals(TextComponentType.WORD, word.getType());
    assertEquals(5, word.getChildren().size());
  }

  @Test
  void testLexemeCreation() {
    Lexeme lexeme = new Lexeme();
    Word word = new Word();
    word.add(new Symbol('H'));
    word.add(new Symbol('i'));

    lexeme.add(word);
    lexeme.add(new Symbol('!'));

    assertEquals("Hi!", lexeme.getText());
    assertEquals(TextComponentType.LEXEME, lexeme.getType());
  }

  @Test
  void testSentenceCreation() {
    Sentence sentence = new Sentence();


    Lexeme lexeme1 = new Lexeme();
    Word word1 = new Word();
    word1.add(new Symbol('H'));
    word1.add(new Symbol('e'));
    word1.add(new Symbol('l'));
    word1.add(new Symbol('l'));
    word1.add(new Symbol('o'));
    lexeme1.add(word1);


    Lexeme lexeme2 = new Lexeme();
    Word word2 = new Word();
    word2.add(new Symbol('w'));
    word2.add(new Symbol('o'));
    word2.add(new Symbol('r'));
    word2.add(new Symbol('l'));
    word2.add(new Symbol('d'));
    lexeme2.add(word2);

    sentence.add(lexeme1);
    sentence.add(lexeme2);

    assertEquals("Hello world", sentence.getText());
    assertEquals(TextComponentType.SENTENCE, sentence.getType());
    assertEquals(2, sentence.getChildren().size());
  }

  @Test
  void testParagraphCreation() {
    Paragraph paragraph = new Paragraph();


    Sentence sentence1 = new Sentence();
    Lexeme lexeme1 = new Lexeme();
    Word word1 = new Word();
    word1.add(new Symbol('H'));
    word1.add(new Symbol('i'));
    lexeme1.add(word1);
    sentence1.add(lexeme1);


    Sentence sentence2 = new Sentence();
    Lexeme lexeme2 = new Lexeme();
    Word word2 = new Word();
    word2.add(new Symbol('T'));
    word2.add(new Symbol('h'));
    word2.add(new Symbol('e'));
    word2.add(new Symbol('r'));
    word2.add(new Symbol('e'));
    lexeme2.add(word2);
    sentence2.add(lexeme2);

    paragraph.add(sentence1);
    paragraph.add(sentence2);

    String expected = "Hi\nThere";
    assertEquals(expected, paragraph.getText());
    assertEquals(TextComponentType.PARAGRAPH, paragraph.getType());
  }

  @Test
  void testTextCreation() {
    Text text = new Text();


    Paragraph paragraph = new Paragraph();
    Sentence sentence = new Sentence();
    Lexeme lexeme = new Lexeme();
    Word word = new Word();
    word.add(new Symbol('T'));
    word.add(new Symbol('e'));
    word.add(new Symbol('s'));
    word.add(new Symbol('t'));
    lexeme.add(word);
    sentence.add(lexeme);
    paragraph.add(sentence);

    text.add(paragraph);

    assertEquals("Test", text.getText());
    assertEquals(TextComponentType.TEXT, text.getType());
  }

  @Test
  void testComponentRemoval() {
    Sentence sentence = new Sentence();
    Lexeme lexeme1 = new Lexeme();
    Lexeme lexeme2 = new Lexeme();

    sentence.add(lexeme1);
    sentence.add(lexeme2);

    assertEquals(2, sentence.getChildren().size());

    sentence.remove(lexeme1);
    assertEquals(1, sentence.getChildren().size());
    assertTrue(sentence.getChildren().contains(lexeme2));
  }
}