package com.example.batchdemo.junit5;

import java.util.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(OrderAnnotation.class)
class OrderingAndTaggingTest {
  static List<Integer> seq = new ArrayList<>();
  @Test @Order(1) @Tag("fast")
  void first() { seq.add(1); assertEquals(List.of(1), seq); }
  @Test @Order(2) @Tag("fast")
  void second() { seq.add(2); assertEquals(List.of(1,2), seq); }
}