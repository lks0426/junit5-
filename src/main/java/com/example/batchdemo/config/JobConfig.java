package com.example.batchdemo.config;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.support.ListItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
import com.example.batchdemo.batch.CollectingItemWriter;

@Configuration
public class JobConfig {
  @Bean
  public List<String> outputCollector() { return new CopyOnWriteArrayList<>(); }

  @Bean
  public ItemReader<String> reader() { return new ListItemReader<>(List.of("foo","bar","baz")); }

  @Bean
  public ItemProcessor<String, String> processor() { return s -> s.toUpperCase(); }

  @Bean
  public ItemWriter<String> writer(List<String> outputCollector) { return new CollectingItemWriter(outputCollector); }

  @Bean
  public Step demoStep(JobRepository jobRepository, PlatformTransactionManager tx,
                       ItemReader<String> reader, ItemProcessor<String,String> processor, ItemWriter<String> writer) {
    return new StepBuilder("demoStep", jobRepository)
        .<String,String>chunk(3, tx)
        .reader(reader)
        .processor(processor)
        .writer(writer)
        .build();
  }

  @Bean
  public Job demoJob(JobRepository jobRepository, Step demoStep) {
    return new JobBuilder("demoJob", jobRepository)
        .incrementer(new RunIdIncrementer())
        .start(demoStep)
        .build();
  }
}