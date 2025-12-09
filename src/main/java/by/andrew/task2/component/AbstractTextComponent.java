package by.andrew.task2.component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class AbstractTextComponent implements TextComponent {
  protected final List<TextComponent> children = new ArrayList<>();
  protected final TextComponentType type;

  protected AbstractTextComponent(TextComponentType type) {
    this.type = type;
  }

  @Override
  public void add(TextComponent component) {
    children.add(component);
  }

  @Override
  public void remove(TextComponent component) {
    children.remove(component);
  }

  @Override
  public List<TextComponent> getChildren() {
    return Collections.unmodifiableList(children);
  }

  @Override
  public TextComponentType getType() {
    return type;
  }

  @Override
  public String toString() {
    return getText();
  }
}
