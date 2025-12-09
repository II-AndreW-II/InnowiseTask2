package by.andrew.task2.component;

public interface TextVisitor {
  void visitText(Text text);
  void visitParagraph(Paragraph paragraph);
  void visitSentence(Sentence sentence);
  void visitLexeme(Lexeme lexeme);
  void visitWord(Word word);
  void visitSymbol(Symbol symbol);
}
