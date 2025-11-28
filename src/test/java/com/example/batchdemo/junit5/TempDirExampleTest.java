package com.example.batchdemo.junit5;

import java.io.IOException;
import java.nio.file.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class TempDirExampleTest {
  @TempDir Path tempDir;
  @Test void writeFile() throws IOException {
    Path p = tempDir.resolve("a.txt");
    Files.writeString(p, "x");
    assertTrue(Files.exists(p));
  }
}