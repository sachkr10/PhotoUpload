package com.photo.photo_backup.scheduler;

import com.photo.photo_backup.service.PhotoService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PhotoScheduler {
    private final PhotoService photoService;
    @Scheduled(fixedRate = 60000)
    public void scanPhotos(){
        System.out.println("Scanning Photos...!");
        photoService.getPhotos().forEach(photo ->
                System.out.println(photo.getName())
        );
    }
}
