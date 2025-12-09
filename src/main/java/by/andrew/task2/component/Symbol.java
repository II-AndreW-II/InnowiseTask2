package by.andrew.task2.component;

public class Symbol extends AbstractTextComponent {
  private final char value;

  public Symbol(char value) {
    super(TextComponentType.SYMBOL);
    this.value = value;
  }

  public char getValue() {
    return value;
  }

  @Override
  public String getText() {
    return String.valueOf(value);
  }

  @Override
  public void add(TextComponent component) {
    throw new UnsupportedOperationException("Symbol is a leaf component");
  }

  @Override
  public void remove(TextComponent component) {
    throw new UnsupportedOperationException("Symbol is a leaf component");
  }

  @Override
  public void accept(TextVisitor visitor) {
    visitor.visitSymbol(this);
  }
}
