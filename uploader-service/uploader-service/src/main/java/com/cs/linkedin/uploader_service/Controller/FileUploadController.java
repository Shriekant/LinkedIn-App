package com.cs.linkedin.uploader_service.Controller;

import com.cs.linkedin.uploader_service.service.FileUploaderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * Author: Shrikant Kundur
 * Created on: 28-04-2026 at 15:45
 * Description: [Write description here]
 */

@RequestMapping("/file")
@RestController
@RequiredArgsConstructor
public class FileUploadController {

    private final FileUploaderService fileUploaderService;

    @PostMapping
    public ResponseEntity<String> uploadImage(@RequestParam MultipartFile file)
    {
        String s = fileUploaderService.uploadFile(file);
        return ResponseEntity.ok(s);
    }
}
