package com.example.FileDemo.services.impl;

import com.example.FileDemo.services.fileService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class fileServiceImpl implements fileService {

    @Override
    public String upload(String path, MultipartFile file) throws IOException {

        String name = file.getOriginalFilename();

        String filePath = path+ File.separator+name;

        File f = new File(path);

        if(!f.exists()){
            f.mkdir();
        }

        Files.copy(file.getInputStream(), Paths.get(filePath));

        return filePath;
    }
}
