package co.istad.koemlay.employeerestfulapi.dto.media;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateMediaRequest(

        @NotBlank(message = "File name is required")
        String fileName,

        @NotBlank(message = "Content type is required")
        String contentType,

        @NotNull(message = "File size is required")
        @PositiveOrZero(message = "File size must be zero or greater")
        Long size,

        @NotBlank(message = "URL is required")
        String url
) {
}
