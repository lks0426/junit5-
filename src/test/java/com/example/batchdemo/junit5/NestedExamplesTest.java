package com.example.batchdemo.junit5;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class NestedExamplesTest {
  @Test void root() { assertTrue(true); }

  @Nested class Inner {
    @Test void inside() { assertEquals(3, "abc".length()); }
  }
}