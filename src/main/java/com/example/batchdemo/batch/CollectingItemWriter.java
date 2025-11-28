package com.example.batchdemo.batch;

import java.util.List;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;

public class CollectingItemWriter implements ItemWriter<String> {
  private final List<String> target;
  public CollectingItemWriter(List<String> target) { this.target = target; }
  @Override
  public void write(Chunk<? extends String> items) {
    target.addAll(items.getItems());
  }
}