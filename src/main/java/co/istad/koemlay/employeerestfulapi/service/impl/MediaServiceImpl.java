package co.istad.koemlay.employeerestfulapi.service.impl;

import co.istad.koemlay.employeerestfulapi.domain.Media;
import co.istad.koemlay.employeerestfulapi.dto.media.CreateMediaRequest;
import co.istad.koemlay.employeerestfulapi.dto.media.MediaResponse;
import co.istad.koemlay.employeerestfulapi.repository.MediaRepository;
import co.istad.koemlay.employeerestfulapi.service.MediaService;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class MediaServiceImpl implements MediaService {

    private final MediaRepository mediaRepository;

    @Override
    public MediaResponse createMedia(CreateMediaRequest request) {

        Media media = new Media();

        media.setFileName(request.fileName());
        media.setContentType(request.contentType());
        media.setSize(request.size());
        media.setUrl(request.url());

        Media savedMedia = mediaRepository.save(media);

        return mapToResponse(savedMedia);
    }

    @Override
    public Page<MediaResponse> getAllMedias(Pageable pageable) {

        return mediaRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Override
    public MediaResponse getMediaById(Long id) {

        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Media not found with ID: " + id
                ));

        return mapToResponse(media);
    }

    @Override
    public MediaResponse updateMedia(Long id, CreateMediaRequest request) {

        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Media not found with ID: " + id
                ));

        media.setFileName(request.fileName());
        media.setContentType(request.contentType());
        media.setSize(request.size());
        media.setUrl(request.url());

        Media updatedMedia = mediaRepository.save(media);

        return mapToResponse(updatedMedia);
    }

    @Override
    public void deleteMedia(Long id) {

        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Media not found with ID: " + id
                ));

        mediaRepository.delete(media);
    }

    private MediaResponse mapToResponse(Media media) {

        return new MediaResponse(
                media.getId(),
                media.getFileName(),
                media.getContentType(),
                media.getSize(),
                media.getUrl(),
                media.getCreatedAt(),
                media.getUpdatedAt()
        );
    }
}
