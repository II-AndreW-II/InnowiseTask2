package by.andrew.task2.reader.impl;

import by.andrew.task2.exception.TextProcessingException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TextFileReaderImplTest {

  @Test
  void testReadExistingFile() throws TextProcessingException {
    TextFileReaderImpl reader = new TextFileReaderImpl();
    String result = reader.readFile("data/example.txt");

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains("It has survived"));
    assertTrue(result.contains("Bye."));
  }

  @Test
  void testReadNonExistentFile() {
    TextFileReaderImpl reader = new TextFileReaderImpl();

    TextProcessingException exception = assertThrows(TextProcessingException.class, () ->
      reader.readFile("data/nonexistent.txt")
    );

    assertNotNull(exception.getMessage());
    assertTrue(exception.getMessage().contains("File does not exist"));
    assertTrue(exception.getMessage().contains("data/nonexistent.txt"));
  }

  @Test
  void testReadFileWithNullPath() {
    TextFileReaderImpl reader = new TextFileReaderImpl();

    assertThrows(NullPointerException.class, () ->
      reader.readFile(null)
    );
  }

  @Test
  void testReadFileWithEmptyPath() {
    TextFileReaderImpl reader = new TextFileReaderImpl();

    TextProcessingException exception = assertThrows(TextProcessingException.class, () ->
      reader.readFile("")
    );

    assertNotNull(exception.getMessage());
  }

  @Test
  void testReadFileWithDirectoryPath() {
    TextFileReaderImpl reader = new TextFileReaderImpl();

    TextProcessingException exception = assertThrows(TextProcessingException.class, () ->
      reader.readFile("data")
    );

    assertNotNull(exception.getMessage());
  }
}
