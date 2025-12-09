package by.andrew.task2.reader;

import by.andrew.task2.exception.TextProcessingException;

public interface TextFileReader {
  String readFile(String filePath) throws TextProcessingException;
}

