package com.example.batchdemo.junit5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

interface HasDefaultTests {
  @Test
  default void defaultTest() { assertEquals(2, 1 + 1); }
}