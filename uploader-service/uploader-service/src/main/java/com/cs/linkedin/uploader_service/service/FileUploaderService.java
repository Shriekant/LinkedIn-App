package com.cs.linkedin.uploader_service.service;

import org.springframework.web.multipart.MultipartFile;

/**
 * Author: Shrikant Kundur
 * Created on: 27-04-2026 at 17:38
 * Description: [Write description here]
 */
public interface FileUploaderService {

    String uploadFile(MultipartFile file);
}
