package com.photo.photo_backup;

import com.photo.photo_backup.dto.PhotoInfo;
import com.photo.photo_backup.service.PhotoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/allPhotos")
@RequiredArgsConstructor
public class controller {
    private final PhotoService photoService;
    @GetMapping
    public List<PhotoInfo> allPhotos(){
        return photoService.getPhotoInfo();
    }
}
