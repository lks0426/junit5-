package com.example.batchdemo.junit5;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.OS;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

class ExceptionAndAssumptionTest {
  @Test void throwsEx() { assertThrows(IllegalArgumentException.class, () -> { throw new IllegalArgumentException(); }); }
  @Test void assumption() { assumeTrue(System.getProperty("os.name").toLowerCase().contains("windows")); assertTrue(true); }
}