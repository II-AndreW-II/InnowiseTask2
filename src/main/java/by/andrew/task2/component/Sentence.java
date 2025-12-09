package by.andrew.task2.component;

public class Sentence extends AbstractTextComponent {
  public Sentence() {
    super(TextComponentType.SENTENCE);
  }

  @Override
  public String getText() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < children.size(); i++) {
      sb.append(children.get(i).getText());
      if (i < children.size() - 1) {
        sb.append(" ");
      }
    }
    return sb.toString();
  }

  @Override
  public void accept(TextVisitor visitor) {
    visitor.visitSentence(this);
  }
}
