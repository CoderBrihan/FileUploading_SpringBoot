package com.example.FileDemo.services;


import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public interface fileService {

    String upload(String path, MultipartFile file) throws IOException;
}
