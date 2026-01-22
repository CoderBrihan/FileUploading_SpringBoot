package com.example.FileDemo.controller;

import com.example.FileDemo.payload.fileDTO;
import com.example.FileDemo.services.fileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
@RestController
@RequestMapping("/file")
public class fileController {

    @Autowired
    private fileService fileService;

    @Value("${project.image}")
    private String path;

    @PostMapping("/upload")
    public ResponseEntity<?> fileUpload(@RequestParam("image")MultipartFile file){

        String fileName=null;
        try {
            fileName = fileService.upload(path, file);
        }catch (Exception e){
            return new ResponseEntity<>(new fileDTO(null,"Not uploaded"),HttpStatus.FORBIDDEN);
        }

        return new ResponseEntity<>(new fileDTO(fileName,"uploaded"),HttpStatus.ACCEPTED);
    }
}
