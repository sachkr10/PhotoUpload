package com.photo.photo_backup.service;

import com.photo.photo_backup.dto.PhotoInfo;
import com.photo.photo_backup.exception.PhotoNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class PhotoService {

    @Value("${photo.folder.path}")
    private String photoFolderPath;

    public List<File> getPhotos(){
        File folder = new File(photoFolderPath);
        if(!folder.exists() || !folder.isDirectory()){
            throw new PhotoNotFoundException(photoFolderPath);
           // return Collections.emptyList();
        }
        File[] files = folder.listFiles(file -> file.isFile() &&
                file.getName().toLowerCase().endsWith(".jpg") ||
                file.getName().toLowerCase().endsWith(".jpeg") ||
                file.getName().toLowerCase().endsWith(".png")
        );
        return files !=null ? Arrays.asList(files) : Collections.emptyList();
    }
    public List<PhotoInfo> getPhotoInfo(){
      return  getPhotos().stream().map(file -> new PhotoInfo(
                file.getName(), file.length()
        )).toList();
    }
}
