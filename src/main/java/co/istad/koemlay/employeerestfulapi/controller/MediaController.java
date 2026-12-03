package co.istad.koemlay.employeerestfulapi.controller;

import co.istad.koemlay.employeerestfulapi.dto.media.CreateMediaRequest;
import co.istad.koemlay.employeerestfulapi.dto.media.MediaResponse;
import co.istad.koemlay.employeerestfulapi.service.MediaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/medias")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MediaResponse createMedia(
            @Valid @RequestBody CreateMediaRequest request
    ) {
        return mediaService.createMedia(request);
    }

    @GetMapping
    public Page<MediaResponse> getAllMedias(
            @PageableDefault(size = 10, sort = "id") Pageable pageable
    ) {
        return mediaService.getAllMedias(pageable);
    }

    @GetMapping("/{id}")
    public MediaResponse getMediaById(
            @PathVariable Long id
    ) {
        return mediaService.getMediaById(id);
    }

    @PutMapping("/{id}")
    public MediaResponse updateMedia(
            @PathVariable Long id,
            @Valid @RequestBody CreateMediaRequest request
    ) {
        return mediaService.updateMedia(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMedia(
            @PathVariable Long id
    ) {
        mediaService.deleteMedia(id);
    }
}

