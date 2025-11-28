package com.example.batchdemo.junit5;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.extension.*;

public class CustomExtension implements BeforeAllCallback, BeforeEachCallback, AfterEachCallback, AfterAllCallback {
  static final List<String> events = new ArrayList<>();
  @Override public void beforeAll(ExtensionContext context) { events.add("beforeAll"); }
  @Override public void beforeEach(ExtensionContext context) { events.add("beforeEach"); }
  @Override public void afterEach(ExtensionContext context) { events.add("afterEach"); }
  @Override public void afterAll(ExtensionContext context) { events.add("afterAll"); }
}