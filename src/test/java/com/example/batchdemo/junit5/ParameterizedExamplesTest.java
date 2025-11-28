package com.example.batchdemo.junit5;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.provider.Arguments;

class ParameterizedExamplesTest {
  @ParameterizedTest
  @ValueSource(strings = {"a","ab"})
  void nonEmpty(String s) { assertFalse(s.isEmpty()); }

  @ParameterizedTest
  @CsvSource({"1,2,3","2,3,5"})
  void addsCsv(int a, int b, int sum) { assertEquals(sum, a + b); }

  static Stream<Arguments> lengthData() {
    return Stream.of(Arguments.of("a",1), Arguments.of("abc",3));
  }

  @ParameterizedTest
  @MethodSource("lengthData")
  void length(String s, int len) { assertEquals(len, s.length()); }
}