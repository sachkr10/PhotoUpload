package com.photo.photo_backup.exception;

import java.io.File;

public class PhotoNotFoundException extends RuntimeException{

    public PhotoNotFoundException(String path){
        super("Invalid Path: "+path);
    }
}
