package by.andrew.task2.component;

public class Text extends AbstractTextComponent {
  public Text() {
    super(TextComponentType.TEXT);
  }

  @Override
  public String getText() {
    StringBuilder sb = new StringBuilder();
    for (TextComponent paragraph : children) {
      sb.append(paragraph.getText());
    }
    return sb.toString();
  }

  @Override
  public void accept(TextVisitor visitor) {
    visitor.visitText(this);
  }
}
