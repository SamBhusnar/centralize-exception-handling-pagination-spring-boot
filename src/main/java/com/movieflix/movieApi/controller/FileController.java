package com.movieflix.movieApi.controller;

import com.movieflix.movieApi.service.FileService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@RestController
@RequestMapping("/file")
@RequiredArgsConstructor
public class FileController {
    private  final FileService fileService;
    @Value("${project.poster}")
    private String path;
    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestPart MultipartFile file) throws IOException {
        return  ResponseEntity.ok(fileService.uploadFile(path,file));
    }

    @GetMapping("/resource/{fileName}")
    public  void getResource(@PathVariable String fileName, HttpServletResponse response) throws IOException {
   InputStream inputStream=    fileService.getResource(path,fileName);
   response.setContentType(MediaType.IMAGE_PNG_VALUE);
   // convert inputstream to outputstream
        StreamUtils.copy(inputStream,response.getOutputStream());


    }
}
