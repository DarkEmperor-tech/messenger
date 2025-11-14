package com.example.messenger.service;

import com.example.messenger.model.StoredFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileStorageService {

    StoredFile store(MultipartFile file) throws IOException;

    StoredFile get(Long id);
}
