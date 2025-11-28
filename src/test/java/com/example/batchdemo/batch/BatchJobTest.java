package com.example.batchdemo.batch;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.test.JobLauncherTestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.launch.JobLauncher;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BatchJobTest {
  @Autowired JobLauncherTestUtils utils;
  @Autowired List<String> outputCollector;

  @Test
  void jobCompletes() throws Exception {
    JobExecution e = utils.launchJob(new JobParametersBuilder().addLong("ts", System.currentTimeMillis()).toJobParameters());
    assertEquals(BatchStatus.COMPLETED, e.getStatus());
    assertEquals(List.of("FOO","BAR","BAZ"), outputCollector);
  }

  @TestConfiguration
  static class Cfg {
    @Bean
    JobLauncherTestUtils jobLauncherTestUtils(JobLauncher jobLauncher, Job job) {
      JobLauncherTestUtils t = new JobLauncherTestUtils();
      t.setJobLauncher(jobLauncher);
      t.setJob(job);
      return t;
    }
  }
}