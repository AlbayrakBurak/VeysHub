package com.veyscode.veyshub.v2.repository;

import com.veyscode.veyshub.v2.entity.FileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.io.File;

public interface FileRepository extends JpaRepository<FileEntity, Long> {


    boolean existsByFilePath(String filePath);
}
