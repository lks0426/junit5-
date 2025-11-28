package com.example.batchdemo.junit5;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import static org.junit.jupiter.api.Assertions.*;

class ConditionalExampleTest {
  @Test
  @EnabledOnOs(OS.WINDOWS)
  void windowsOnly() { assertTrue(true); }

  @Test
  @EnabledIfSystemProperty(named = "user.name", matches = ".*")
  void propertyMatches() { assertTrue(true); }
}