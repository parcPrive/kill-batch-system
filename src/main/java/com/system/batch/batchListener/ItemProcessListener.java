package com.system.batch.batchListener;

import jakarta.annotation.Nullable;
import org.springframework.batch.core.StepListener;

public interface ItemProcessListener<T,S> extends StepListener {
    default void beforeChunk(T item){}
    default void afterProcess(T itme, @Nullable S result){}
    default void onProcessError(T item, Exception e) {}

}
