package com.veyscode.veyshub.v2.mapper;

import com.veyscode.veyshub.v2.dto.FIleRequest;
import com.veyscode.veyshub.v2.dto.FileResponse;
import com.veyscode.veyshub.v2.entity.FileEntity;
import org.springframework.stereotype.Component;

@Component
public class FileMapper {

    public FileResponse toFileResponse(FileEntity file) {
        FileResponse response = new FileResponse();
        response.setId(file.getId());
        response.setCompanyName(file.getCompanyName());
        response.setProjectName(file.getProjectName());
        return response;
}

   public FileEntity toFileEntity(FIleRequest request,String filePath) {
       FileEntity entity = new FileEntity();
       entity.setFilePath(filePath);
       entity.setProjectName(request.getProjectName());
       entity.setCompanyName(request.getCompanyName());
       return entity;
   }


}
