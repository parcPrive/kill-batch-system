//package com.system.batch.batchConfig;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.batch.core.StepContribution;
//import org.springframework.batch.core.scope.context.ChunkContext;
//import org.springframework.batch.core.step.tasklet.Tasklet;
//import org.springframework.batch.repeat.RepeatStatus;
//import org.springframework.context.annotation.Configuration;
//
//
//
//@Slf4j
//public class ZombieProcessCleanupTasklet implements Tasklet {
//    private final int processesToKill = 10;
//    private int killedProcesses = 0;
//
//    @Override
//    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
//        killedProcesses++;
//        log.info("프로세스 강제 종료 ... ({}/{})", killedProcesses, processesToKill);
//
//        if(killedProcesses >= processesToKill){
//            return RepeatStatus.FINISHED;
//        }
//        return RepeatStatus.CONTINUABLE;
//    }
//}
