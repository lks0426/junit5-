package com.example.batchdemo.junit5;

import java.time.Duration;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class RepeatedAndTimeoutTest {
  @RepeatedTest(3)
  void repeated() { assertTrue(System.currentTimeMillis() > 0); }

  @Test
  void timeout() { assertTimeout(Duration.ofMillis(50), () -> Thread.sleep(10)); }
}