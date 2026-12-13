package blog01.config;

import java.nio.file.Path;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private  final String uploadDirectory;

    public WebConfig(@Value("${app.upload-dir}") String dir){
        this.uploadDirectory = dir;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry){
        String location = Path.of(uploadDirectory).toAbsolutePath().toUri().toString();
        
        if (!location.endsWith("/")){
            location += "/";
        }

        registry.addResourceHandler("/uploads/**")
        .addResourceLocations(location);
    }
}