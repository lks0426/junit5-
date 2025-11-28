package com.example.batchdemo.junit5;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class DynamicExamplesTest {
  @TestFactory
  Stream<DynamicTest> dyn() {
    List<String> data = List.of("a","bb","ccc");
    return data.stream().map(s -> DynamicTest.dynamicTest("len " + s, () -> assertEquals(s.length(), s.length())));
  }
}