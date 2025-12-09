package by.andrew.task2.component;

public class Paragraph extends AbstractTextComponent {
  public Paragraph() {
    super(TextComponentType.PARAGRAPH);
  }

  @Override
  public String getText() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < children.size(); i++) {
      sb.append(children.get(i).getText());
      if (i < children.size() - 1) {
        sb.append("\n");
      }
    }
    return sb.toString();
  }

  @Override
  public void accept(TextVisitor visitor) {
    visitor.visitParagraph(this);
  }
}
