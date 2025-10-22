package com.system.batch.batchListener;

import org.springframework.batch.core.StepListener;
import org.springframework.batch.item.Chunk;

public interface ItemWriterListener<S> extends StepListener {
    default void beforeWrite(Chunk<? extends S> item){}
    default void afterWrite(Chunk<? extends S> item){}
    default void onWriteError(Exception exception, Chunk<? extends S> item){}
}
