package com.example.JobPortal.Utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUploadUtils {
    
    private static final Logger logger = LoggerFactory.getLogger(FileUploadUtils.class);

    public static String saveFiles(String uploadDir, MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            logger.warn("File is null or empty, skipping upload");
            return null;
        }

        File dir = new File(uploadDir);
        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            if (created) {
                logger.info("Created upload directory: {}", dir.getAbsolutePath());
            }
        }
        
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                Path filePath = Paths.get(uploadDir, fileName);
                Files.write(filePath, file.getBytes());

        logger.info("File saved successfully: {}", filePath.toString());
        return uploadDir + "/" + fileName;
    }
}

