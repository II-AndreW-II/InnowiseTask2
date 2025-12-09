package by.andrew.task2.reader.impl;

import by.andrew.task2.exception.TextProcessingException;
import by.andrew.task2.reader.TextFileReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TextFileReaderImpl implements TextFileReader {
  @Override
  public String readFile(String filePath) throws TextProcessingException {
    try {
      Path path = Paths.get(filePath);
      if (!Files.exists(path)) {
        throw new TextProcessingException("File does not exist: " + filePath);
      }
      return Files.readString(path);
    } catch (IOException e) {
      throw new TextProcessingException("Error reading file: " + filePath + ", " + e.getMessage(), e);
    }
  }
}

