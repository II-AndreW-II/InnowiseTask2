package by.andrew.task2.util;

import by.andrew.task2.component.*;
import by.andrew.task2.parser.TextParser;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class CharacterCounterTest {

  @Test
  void testCountCharactersEmptyText() {
    Text text = new Text();
    int count = CharacterCounter.countCharacters(text);
    assertEquals(0, count);
  }

  @Test
  void testCountCharactersSimpleText() {
    Text text = new Text();
    Paragraph paragraph = new Paragraph();
    Sentence sentence = new Sentence();
    Lexeme lexeme = new Lexeme();
    Word word = new Word();


    word.add(new Symbol('H'));
    word.add(new Symbol('e'));
    word.add(new Symbol('l'));
    word.add(new Symbol('l'));
    word.add(new Symbol('o'));

    lexeme.add(word);
    sentence.add(lexeme);
    paragraph.add(sentence);
    text.add(paragraph);

    int count = CharacterCounter.countCharacters(text);
    assertEquals(5, count);
  }

  @Test
  void testCountCharactersWithPunctuation() {
    Text text = new Text();
    Paragraph paragraph = new Paragraph();
    Sentence sentence = new Sentence();
    Lexeme lexeme = new Lexeme();
    Word word = new Word();


    word.add(new Symbol('H'));
    word.add(new Symbol('i'));
    lexeme.add(word);

    lexeme.add(new Symbol('!'));

    sentence.add(lexeme);
    paragraph.add(sentence);
    text.add(paragraph);

    int count = CharacterCounter.countCharacters(text);
    assertEquals(3, count);
  }

  @Test
  void testCountCharactersComplexText() {
    TextParser parser = new TextParser();
    String input = "Hello world.";
    Text text = parser.parse(input);

    int count = CharacterCounter.countCharacters(text);

    assertEquals(12, count);
  }
}



