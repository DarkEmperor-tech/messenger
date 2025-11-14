package com.example.messenger.controller;

import com.example.messenger.model.StoredFile;
import com.example.messenger.service.FileStorageService;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private final FileStorageService fileStorageService;

    public FileController(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    @PostMapping
    public ResponseEntity<Long> upload(@RequestParam("file") MultipartFile file) throws IOException {
        StoredFile stored = fileStorageService.store(file);
        return ResponseEntity.ok(stored.getId());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FileSystemResource> download(@PathVariable Long id) {
        StoredFile stored = fileStorageService.get(id);
        File file = new File(stored.getPath());
        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }
        FileSystemResource resource = new FileSystemResource(file);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename="" + stored.getOriginalName() + """)
                .contentType(MediaType.parseMediaType(stored.getContentType()))
                .contentLength(stored.getSize())
                .body(resource);
    }
}
