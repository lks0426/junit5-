package com.example.batchdemo.junit5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BasicsTest {
  @Test
  void adds() { assertEquals(4, 2 + 2); }

  @Test
  void truth() { assertTrue("abc".startsWith("a")); }
}