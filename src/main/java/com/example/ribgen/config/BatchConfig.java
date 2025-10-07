package com.example.ribgen.config;

import com.example.ribgen.dto.RibCsvDto;
import com.example.ribgen.model.Rib;
import com.example.ribgen.repository.RibRepository;
import com.example.ribgen.service.RibService;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfig {

    @Autowired
    private RibService ribService;
    
    @Autowired
    private RibRepository ribRepository;

    // Reader : Lit le fichier CSV
    @Bean
    public ItemReader<RibCsvDto> csvReader() {
        FlatFileItemReader<RibCsvDto> reader = new FlatFileItemReader<>();
        reader.setResource(new ClassPathResource("ribs_import.csv"));
        reader.setLinesToSkip(1); // Skip header
        
        DefaultLineMapper<RibCsvDto> lineMapper = new DefaultLineMapper<>();
        DelimitedLineTokenizer tokenizer = new DelimitedLineTokenizer();
        tokenizer.setNames("codeDevise", "codeAgence", "serieCompte");
        
        BeanWrapperFieldSetMapper<RibCsvDto> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(RibCsvDto.class);
        
        lineMapper.setLineTokenizer(tokenizer);
        lineMapper.setFieldSetMapper(fieldSetMapper);
        reader.setLineMapper(lineMapper);
        
        return reader;
    }

    // Processor : Transforme CSV en RIB via votre service
    @Bean
    public ItemProcessor<RibCsvDto, Rib> ribProcessor() {
        return csvDto -> {
            try {
                return ribService.genererRib(
                    csvDto.getCodeDevise(),
                    csvDto.getCodeAgence(), 
                    csvDto.getSerieCompte()
                );
            } catch (Exception e) {
                System.err.println("Erreur traitement ligne: " + e.getMessage());
                return null; // Skip cette ligne
            }
        };
    }

    // Writer : Sauvegarde en BDD
    @Bean
    public ItemWriter<Rib> ribWriter() {
        RepositoryItemWriter<Rib> writer = new RepositoryItemWriter<>();
        writer.setRepository(ribRepository);
        writer.setMethodName("save");
        return writer;
    }

    // Step : Lecture → Traitement → Écriture
    @Bean
    public Step ribImportStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("ribImportStep", jobRepository)
                .<RibCsvDto, Rib>chunk(10, transactionManager)
                .reader(csvReader())
                .processor(ribProcessor())
                .writer(ribWriter())
                .build();
    }

    // Job : Orchestration
    @Bean
    public Job ribImportJob(JobRepository jobRepository, Step ribImportStep) {
        return new JobBuilder("ribImportJob", jobRepository)
                .start(ribImportStep)
                .build();
    }
}