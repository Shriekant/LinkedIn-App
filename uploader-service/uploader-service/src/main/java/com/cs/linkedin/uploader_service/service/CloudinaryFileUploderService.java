package com.cs.linkedin.uploader_service.service;

import com.cloudinary.Cloudinary;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

/**
 * Author: Shrikant Kundur
 * Created on: 27-04-2026 at 17:39
 * Description: [Write description here]
 */

@Service
@RequiredArgsConstructor
@Slf4j
public class CloudinaryFileUploderService implements FileUploaderService{

    private final Cloudinary cloudinary;

    @Override
    public String uploadFile(MultipartFile file) {
        try
        {
            Map upload = cloudinary.uploader().upload(file.getBytes(), Map.of());
            return upload.get("secure_url").toString();
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
