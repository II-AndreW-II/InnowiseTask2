package by.andrew.task2.service;

import by.andrew.task2.component.Text;

public interface TextProcessingService {
  String findMaxSentencesWithSameWords(Text text);
  String sortSentencesByLexemeCount(Text text);
  String swapFirstLastLexemes(Text text);
}
