package com.system.batch.batchListener;

import org.springframework.batch.core.JobExecution;

public interface JobExecutionListener {
    default void beforeJob(JobExecution jobExecution) {}
    default void afterJob(JobExecution jobExecution) {}
}
