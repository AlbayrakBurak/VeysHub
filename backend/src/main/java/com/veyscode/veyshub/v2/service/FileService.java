package com.veyscode.veyshub.v2.service;

import com.veyscode.veyshub.v2.dto.FIleRequest;
import com.veyscode.veyshub.v2.dto.FileResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    void upload(MultipartFile file, FIleRequest request);
    byte[] getFile(long id);
    void deleteFile(long id);
    Page<FileResponse> getAllFilesMetaData(Pageable pageable);
    FileResponse getFileMetaData(long id);
}
