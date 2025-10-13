package com.veyscode.veyshub.v2.service;

import com.veyscode.veyshub.common.exception.FileNotFoundException;
import com.veyscode.veyshub.common.exception.FileSaveException;
import com.veyscode.veyshub.v2.dto.FIleRequest;
import com.veyscode.veyshub.v2.dto.FileResponse;
import com.veyscode.veyshub.v2.entity.FileEntity;
import com.veyscode.veyshub.v2.mapper.FileMapper;
import com.veyscode.veyshub.v2.repository.FileRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class FileServiceImpl implements FileService {
    @Value("${file.upload-dir:uploads}")
    private String uploadDir;
    private final FileRepository fileRepository;
    private final FileMapper fileMapper;
    public FileServiceImpl(FileRepository fileRepository, FileMapper fileMapper) {
        this.fileRepository = fileRepository;
        this.fileMapper = fileMapper;
    }


    @Override
    public void upload(MultipartFile file, FIleRequest fIleRequest) {
        try {
            Path uploadPath = Paths.get(uploadDir, "proposals");
            if (Files.notExists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String cleanCompanyName = fIleRequest.getCompanyName()
                    .replaceAll("[^a-zA-Z0-9\\s-]", "")
                    .trim();
            String cleanProjectName = fIleRequest.getProjectName()
                    .replaceAll("[^a-zA-Z0-9\\s-]", "")
                    .trim();

            String filename = cleanCompanyName + " - " + cleanProjectName + " - Teklif Dosyası.pdf";

            if (filename.length() > 255) {
                filename = cleanCompanyName.substring(0, Math.min(50, cleanCompanyName.length())) +
                        " - " + cleanProjectName.substring(0, Math.min(50, cleanProjectName.length())) +
                        " - Teklif Dosyası.pdf";
            }

            Path filePath = uploadPath.resolve(filename);
            String relativePath = "uploads/proposals/" + filename;

            int counter = 1;
            while (fileRepository.existsByFilePath(relativePath)) {
                String baseName = filename.substring(0, filename.lastIndexOf(".pdf"));
                filename = baseName + " (" + counter + ").pdf";
                filePath = uploadPath.resolve(filename);
                relativePath = "uploads/proposals/" + filename;
                counter++;
            }

            Files.copy(file.getInputStream(), filePath);

            FileEntity fileEntity = FileEntity.builder()
                    .projectName(filename)
                    .companyName(cleanCompanyName)
                    .filePath(relativePath)
                    .build();

            fileRepository.save(fileEntity);

        } catch (IOException e) {
            throw new FileSaveException("Dosya yüklenirken hata oluştu");
        }
    }
    @Override
    public byte[] getFile(long id) {
        try {
            FileEntity fileEntity =findFile(id);


            Path filePath = Paths.get(uploadDir, "proposals", Paths.get(fileEntity.getFilePath()).getFileName().toString());


            if (!Files.exists(filePath)) {
                throw new FileNotFoundException("Dosya sistemde bulunamadı: " + filePath);
            }

            return Files.readAllBytes(filePath);

        } catch (IOException e) {
            throw new FileNotFoundException("Dosya okunurken hata oluştu");
        }
    }


    @Override
    public void deleteFile(long id) {
        FileEntity entity= findFile(id);
        fileRepository.delete(entity);
    }

    @Override
    public Page<FileResponse> getAllFilesMetaData(Pageable pageable) {
        return fileRepository.findAll(pageable).map(fileMapper::toFileResponse);
    }

    @Override
    public FileResponse getFileMetaData(long id) {

        return fileMapper.toFileResponse(findFile(id));
    }
    public FileEntity findFile(long id) {
        return fileRepository.findById(id).orElseThrow();
    }


}
