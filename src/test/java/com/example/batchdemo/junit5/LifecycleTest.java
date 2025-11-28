package com.example.batchdemo.junit5;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class LifecycleTest {
  int counter = 0;
  @BeforeAll void beforeAll() { counter = 1; }
  @BeforeEach void beforeEach() { counter++; }
  @Test void t1() { assertTrue(counter > 1); }
  @Test void t2() { assertTrue(counter > 1); }
  @AfterEach void afterEach() {}
  @AfterAll void afterAll() {}
}