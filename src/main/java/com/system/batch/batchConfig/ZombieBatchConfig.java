//package com.system.batch.batchConfig;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.batch.core.Job;
//import org.springframework.batch.core.Step;
//import org.springframework.batch.core.job.builder.JobBuilder;
//import org.springframework.batch.core.repository.JobRepository;
//import org.springframework.batch.core.step.builder.StepBuilder;
//import org.springframework.batch.core.step.tasklet.Tasklet;
//import org.springframework.batch.support.transaction.ResourcelessTransactionManager;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.transaction.PlatformTransactionManager;
//
//@Configuration
//@Slf4j
//public class ZombieBatchConfig {
//    private final JobRepository jobRepository;
//    private final PlatformTransactionManager transactionManager;
//
//    public ZombieBatchConfig(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
//        this.jobRepository = jobRepository;
//        this.transactionManager = transactionManager;
//    }
//
//    @Bean
//    public Tasklet zombieProcessCleanupTasklet(){
//        System.out.println("빈생성");
//        return new ZombieProcessCleanupTasklet();
//    }
//
//    @Bean
//    public Step zombieCleanupStep(){
//        return new StepBuilder("zombieCleanupStep", jobRepository)
////            .tasklet(zombieProcessCleanupTasklet(), transactionManager) // 데이터베이스를 사용한다면 트랜잭션을 사용하기 위해서
//            .tasklet(zombieProcessCleanupTasklet(), new ResourcelessTransactionManager()) // ResourcelessTransactionManager는 no-op(아무것도 하지 않는) 방식으로 동작하는 PlatformTransactionManager 구현체로, 이를 사용하면 불필요한 DB 트랜잭션 처리를 생략할 수 있다.
//            .build();
//    }
//
//    @Bean
//    public Job zombieCleanupJob(){
//        return new JobBuilder("zombieCleanupJob", jobRepository)
//            .start(zombieCleanupStep())
//            .build();
//    }
//}
