package blog01.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.io.InputStream;
import java.lang.module.ResolutionException;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;

@Service
public class FileStorageService {
    private final Path root;

    Map<String, String> validTypes = Map.of(
            "image/jpeg", ".jpg",
            "image/png", ".png",
            "video/mp4", ".mp4"
    );

    public FileStorageService(@Value("${app.upload-dir}") String directory){
        this.root = Path.of(directory);
    }


    public String save(MultipartFile file) throws IOException{
        String type = file.getContentType();
        
        if(type.isEmpty() || type == null || !this.validTypes.containsKey(type)){ 
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The file extension is not valid");
        }

        Files.createDirectories(root);
        
        String name = UUID.randomUUID() + this.validTypes.get(type);

        try (InputStream in = file.getInputStream()){
            Files.copy(in,root.resolve(name));
        }

        return name;
    }

    public void delete(String filename) throws IOException{
        Files.deleteIfExists(root.resolve(filename));
    }

}
