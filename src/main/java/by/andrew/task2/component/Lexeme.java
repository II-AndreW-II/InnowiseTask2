package by.andrew.task2.component;

public class Lexeme extends AbstractTextComponent {
  public Lexeme() {
    super(TextComponentType.LEXEME);
  }

  @Override
  public String getText() {
    StringBuilder sb = new StringBuilder();
    for (TextComponent component : children) {
      sb.append(component.getText());
    }
    return sb.toString();
  }

  @Override
  public void accept(TextVisitor visitor) {
    visitor.visitLexeme(this);
  }
}
