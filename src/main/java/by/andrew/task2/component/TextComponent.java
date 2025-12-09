package by.andrew.task2.component;

import java.util.List;

public interface TextComponent {
  void add(TextComponent component);
  void remove(TextComponent component);
  List<TextComponent> getChildren();
  String getText();
  TextComponentType getType();
  void accept(TextVisitor visitor);
}
