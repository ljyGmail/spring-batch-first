package com.atguigu.batch._01_hello;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * ClassName: HelloJob
 * Package: com.atguigu.batch._01_hello
 * Description:
 *
 * @Author: ljy
 * @Create: 2025. 9. 21. 오후 10:58
 * @Version 1.0
 */
@EnableBatchProcessing
@SpringBootApplication
public class HelloJob {

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Bean
    public Tasklet tasklet() {
        return (stepContribution, chunkContext) -> {
            // 要执行的逻辑
            System.out.println("hello spring batch");
            return RepeatStatus.FINISHED;
        };
    }

    @Bean
    public Step step1() {
        // tasklet: step的执行逻辑: 类似于Thread --> 可以执行Runnable接口
        return stepBuilderFactory.get("step1").tasklet(tasklet()).build();
    }

    @Bean
    public Job job() {
        return jobBuilderFactory.get("hello-job").start(step1()).build();
    }

    public static void main(String[] args) {
        SpringApplication.run(HelloJob.class, args);
    }
}
