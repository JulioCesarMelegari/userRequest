package com.jcm.user_request.step;

import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;

import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.lang.NonNull;
import org.springframework.transaction.PlatformTransactionManager;

import com.jcm.user_request.dto.UserDTO;


@Configuration
public class FetchUserDataAndStoreDBStepConfig {

    private final PlatformTransactionManager transactionManager;

    @Value("${batch.chunk-size}")
    private Integer chunkSize;

    FetchUserDataAndStoreDBStepConfig(PlatformTransactionManager transactionManager) {
        this.transactionManager = transactionManager;
    }

    @Bean
    public Step fetchUserDataAndStoreDBStep(@NonNull ItemReader<UserDTO> fetchUserDataReader, @NonNull JobRepository jobRepository,
        ItemWriter<UserDTO> insertUserDataDBWriter) {
        return new StepBuilder("fetchUserDataAndStoreDBStep", jobRepository)
                .<UserDTO, UserDTO>chunk(chunkSize, transactionManager)
                .reader(fetchUserDataReader)
                .writer(insertUserDataDBWriter)
                .build();
        
    }

}
