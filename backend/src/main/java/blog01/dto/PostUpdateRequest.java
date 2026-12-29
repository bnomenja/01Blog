package blog01.dto;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PostUpdateRequest(
    @NotBlank(message = "description is required")
    @Size(min = 3, max = 2000, message = "the description must be between 3-2000 characters")
    String description,

    MultipartFile media,

    Boolean removeMedia
) {}