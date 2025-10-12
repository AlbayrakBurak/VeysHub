package com.veyscode.veyshub.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/api/files")
@CrossOrigin(origins = "http://localhost:3000")
public class FileController {

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    @PostMapping("/upload/proposal")
    public ResponseEntity<String> uploadProposal(
            @RequestParam("file") MultipartFile file,
            @RequestParam("companyName") String companyName,
            @RequestParam("projectName") String projectName) {
        try {
            // Create upload directory if it doesn't exist
            Path uploadPath = Paths.get(uploadDir, "proposals");
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Clean company and project names (remove special characters)
            String cleanCompanyName = companyName.replaceAll("[^a-zA-Z0-9\\s-]", "").trim();
            String cleanProjectName = projectName.replaceAll("[^a-zA-Z0-9\\s-]", "").trim();
            
            // Generate meaningful filename
            String filename = cleanCompanyName + " - " + cleanProjectName + " - Teklif Dosyası.pdf";
            
            // Ensure filename is not too long (max 255 characters)
            if (filename.length() > 255) {
                filename = cleanCompanyName.substring(0, Math.min(50, cleanCompanyName.length())) + 
                          " - " + cleanProjectName.substring(0, Math.min(50, cleanProjectName.length())) + 
                          " - Teklif Dosyası.pdf";
            }
            
            // Add unique suffix if file already exists
            Path filePath = uploadPath.resolve(filename);
            int counter = 1;
            while (Files.exists(filePath)) {
                String baseName = filename.substring(0, filename.lastIndexOf(".pdf"));
                filename = baseName + " (" + counter + ").pdf";
                filePath = uploadPath.resolve(filename);
                counter++;
            }

            // Save file
            Files.copy(file.getInputStream(), filePath);

            // Return relative path for database storage
            String relativePath = "uploads/proposals/" + filename;
            return ResponseEntity.ok(relativePath);

        } catch (IOException e) {
            return ResponseEntity.badRequest().body("Failed to upload file: " + e.getMessage());
        }
    }

    @GetMapping("/download/{filename:.+}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String filename) {
        try {
            Path filePath = Paths.get(uploadDir, "proposals", filename);
            Resource resource = new FileSystemResource(filePath);

            if (!resource.exists()) {
                return ResponseEntity.notFound().build();
            }

            String contentType = Files.probeContentType(filePath);
            if (contentType == null) {
                contentType = "application/octet-stream";
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"")
                    .body(resource);

        } catch (IOException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/delete/{filename:.+}")
    public ResponseEntity<String> deleteFile(@PathVariable String filename) {
        try {
            Path filePath = Paths.get(uploadDir, "proposals", filename);
            Files.deleteIfExists(filePath);
            return ResponseEntity.ok("File deleted successfully");
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("Failed to delete file: " + e.getMessage());
        }
    }
}
