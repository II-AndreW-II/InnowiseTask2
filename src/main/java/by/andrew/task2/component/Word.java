package by.andrew.task2.component;

public class Word extends AbstractTextComponent {
  public Word() {
    super(TextComponentType.WORD);
  }

  @Override
  public String getText() {
    StringBuilder sb = new StringBuilder();
    for (TextComponent symbol : children) {
      sb.append(symbol.getText());
    }
    return sb.toString();
  }

  @Override
  public void accept(TextVisitor visitor) {
    visitor.visitWord(this);
  }
}
