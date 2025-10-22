package com.system.batch.batchListener;

import org.springframework.batch.core.StepListener;
import org.springframework.batch.core.scope.context.ChunkContext;

public interface ChunkListener extends StepListener {
    default void beforeChunk(ChunkContext chunkContext) {}
    default void afterChunk(ChunkContext context) {}
    default void afterChunkError(ChunkContext context) {}
}
