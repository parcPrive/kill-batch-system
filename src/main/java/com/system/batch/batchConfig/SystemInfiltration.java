//package com.system.batch.batchConfig;
//
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.batch.core.Job;
//import org.springframework.batch.core.Step;
//import org.springframework.batch.core.configuration.annotation.JobScope;
//import org.springframework.batch.core.configuration.annotation.StepScope;
//import org.springframework.batch.core.job.builder.JobBuilder;
//import org.springframework.batch.core.repository.JobRepository;
//import org.springframework.batch.core.step.builder.StepBuilder;
//import org.springframework.batch.core.step.tasklet.Tasklet;
//import org.springframework.batch.repeat.RepeatStatus;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.transaction.PlatformTransactionManager;
//
//@Configuration
//@Slf4j
//public class SystemInfiltration {
//    @Bean
//    @JobScope
//    public Job processInfiltrationJob(JobRepository jobRepository, Step infiltrationStep){
//        return new JobBuilder("processInfiltrationJob", jobRepository)
//            .start(infiltrationStep)
//            .build();
//    }
//
//    @Bean
//    public Step infiltrationStep(
//        JobRepository jobRepository,
//        PlatformTransactionManager transactionManager,
//        Tasklet systemInfilrationTasklet){
//        return new StepBuilder("infiltrationStep", jobRepository)
//            .tasklet(systemInfilrationTasklet, transactionManager)
//            .build();
//    }
//
//    @Bean
//    @StepScope
//    @Autowired
//    public Tasklet systemInfilrationTasklet(
//        @Value("#{jobParameters['infiltrationTargets']}") String infiltrationTargets
//    ){
//        return (contribution, chunkContext) -> {
//            String[] targets = infiltrationTargets.split(",");
//            log.info("시스템 침투 시작");
//            log.info("주 타겟: {}", targets[0]);
//            log.info("보조 타겟: {}", targets[1]);
//            log.info("침투 완료");
//            return RepeatStatus.FINISHED;
//        };
//    }
//}
