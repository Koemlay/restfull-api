package co.istad.koemlay.employeerestfulapi.service;

import co.istad.koemlay.employeerestfulapi.dto.media.CreateMediaRequest;
import co.istad.koemlay.employeerestfulapi.dto.media.MediaResponse;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MediaService {

    MediaResponse createMedia(CreateMediaRequest request);

    Page<MediaResponse> getAllMedias(Pageable pageable);

    MediaResponse getMediaById(Long id);

    MediaResponse updateMedia(Long id, CreateMediaRequest request);

    void deleteMedia(Long id);
}
