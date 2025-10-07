package com.example.ribgen.controller;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;

@RestController
@RequestMapping("/batch")
@CrossOrigin(origins = "http://localhost:3000")
public class BatchController {

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private Job ribImportJob;

    @PostMapping("/import-ribs")
    public String importRibs() {
        try {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addLong("startAt", System.currentTimeMillis())
                    .toJobParameters();
                    
            jobLauncher.run(ribImportJob, jobParameters);
            return "Import batch lancé avec succès !";
        } catch (Exception e) {
            return "Erreur lors du lancement du batch: " + e.getMessage();
        }
    }
    
    @PostMapping("/upload-csv")
    public String uploadCsv(@RequestParam("file") MultipartFile file) {
        try {
            // Sauvegarder le fichier dans resources
            String uploadDir = "src/main/resources/";
            String fileName = "ribs_import.csv";
            Path filePath = Paths.get(uploadDir + fileName);
            
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            
            return "Fichier CSV uploadé avec succès !";
        } catch (Exception e) {
            return "Erreur lors de l'upload: " + e.getMessage();
        }
    }
}