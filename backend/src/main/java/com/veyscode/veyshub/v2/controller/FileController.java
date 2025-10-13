package com.veyscode.veyshub.v2.controller;

import com.veyscode.veyshub.v2.dto.FIleRequest;
import com.veyscode.veyshub.v2.dto.FileResponse;
import com.veyscode.veyshub.v2.service.FileService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/v2/files")
public class FileController {
    private final FileService fileService;
    public FileController(FileService fileService) {
        this.fileService = fileService;

    }

    @PostMapping("/upload")

    public void upload(@RequestParam("file") MultipartFile file,
                       @RequestPart("meta") FIleRequest fileRequest) {
        fileService.upload(file, fileRequest);
    }
    @GetMapping("/download")
    public ResponseEntity<Resource> downloadFile(@RequestParam("fileId") long fileId) {
        FileResponse fileResponse = fileService.getFileMetaData(fileId);
        byte[] fileBytes = fileService.getFile(fileId);

        ByteArrayResource resource = new ByteArrayResource(fileBytes);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + fileResponse.getProjectName() + "\"")
                .body(resource);
    }

    @GetMapping("/{id}")
    public FileResponse get(@PathVariable("id") long id) {
        return fileService.getFileMetaData(id);
    }

    @GetMapping("/all")
    public Page<FileResponse> getAllFiles(Pageable pageable) {
        return fileService.getAllFilesMetaData(pageable);
    }

    @DeleteMapping("/{id}")
    public void deleteFile(@PathVariable("id") long id) {
        fileService.deleteFile(id);
    }



}
