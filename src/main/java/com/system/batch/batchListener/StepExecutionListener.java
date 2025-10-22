package com.system.batch.batchListener;

import jakarta.annotation.Nullable;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.StepListener;

public interface StepExecutionListener extends StepListener {
    default void beforeStep(){}

    @Nullable
    default ExitStatus afterStep(StepExecution stepExecution) {
    return null;
    }
}
