package com.movieflix.movieApi.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileServiceImpl implements FileService {
    @Override
    public String uploadFile(String path, MultipartFile file) throws IOException {
        // get name of the file
        String name = file.getOriginalFilename();
        // to get file path
        String filePath = path + File.separator + name;
        // create a file object
        File f = new File(filePath);
        //  if file does not exist
        if (!f.exists()) {
            f.getParentFile().mkdirs();
        }
        // copty the file or upload file to the path
        Files.copy(file.getInputStream(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);

        return  name;
    }

    @Override
    public InputStream getResource(String path, String fileName) throws FileNotFoundException {
        String filepath=path+File.separator+fileName;
        return  new FileInputStream(filepath);
    }
}
