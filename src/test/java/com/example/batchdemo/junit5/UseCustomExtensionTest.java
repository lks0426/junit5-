package com.example.batchdemo.junit5;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(CustomExtension.class)
class UseCustomExtensionTest {
  @Test void runs() { assertTrue(true); }
}