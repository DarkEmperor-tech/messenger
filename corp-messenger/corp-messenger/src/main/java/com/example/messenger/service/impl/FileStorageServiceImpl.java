package com.example.messenger.service.impl;

import com.example.messenger.model.StoredFile;
import com.example.messenger.model.User;
import com.example.messenger.repository.StoredFileRepository;
import com.example.messenger.service.FileStorageService;
import com.example.messenger.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    private final StoredFileRepository storedFileRepository;
    private final UserService userService;
    private final Path rootDir;

    public FileStorageServiceImpl(StoredFileRepository storedFileRepository,
                                  UserService userService,
                                  @Value("${messenger.files.root-dir:/var/messenger/files}") String rootDir) throws IOException {
        this.storedFileRepository = storedFileRepository;
        this.userService = userService;
        this.rootDir = Paths.get(rootDir);
        initDirectory();
    }

    private void initDirectory() throws IOException {
        if (!Files.exists(rootDir)) {
            Files.createDirectories(rootDir);
        }
        try {
            Set<PosixFilePermission> perms = PosixFilePermissions.fromString("rwxr-x---");
            Files.setPosixFilePermissions(rootDir, perms);
        } catch (UnsupportedOperationException ignored) {
        }
    }

    @Override
    @Transactional
    public StoredFile store(MultipartFile file) throws IOException {
        User uploader = userService.getCurrentUser();
        String ext = "";
        String name = file.getOriginalFilename();
        if (name != null && name.contains(".")) {
            ext = name.substring(name.lastIndexOf('.'));
        }
        String storedName = UUID.randomUUID() + ext;
        Path target = rootDir.resolve(storedName);
        Files.copy(file.getInputStream(), target);

        StoredFile storedFile = StoredFile.builder()
                .originalName(name == null ? storedName : name)
                .contentType(file.getContentType() == null ? "application/octet-stream" : file.getContentType())
                .size(file.getSize())
                .path(target.toAbsolutePath().toString())
                .uploadedAt(OffsetDateTime.now())
                .uploader(uploader)
                .build();
        return storedFileRepository.save(storedFile);
    }

    @Override
    @Transactional(readOnly = true)
    public StoredFile get(Long id) {
        return storedFileRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("File not found"));
    }
}
