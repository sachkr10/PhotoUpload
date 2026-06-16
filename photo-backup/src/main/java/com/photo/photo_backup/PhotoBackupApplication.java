package com.photo.photo_backup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PhotoBackupApplication {

	public static void main(String[] args) {
		SpringApplication.run(PhotoBackupApplication.class, args);
	}

}
