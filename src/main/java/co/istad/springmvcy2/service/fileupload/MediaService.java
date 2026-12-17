package co.istad.springmvcy2.service.fileupload;

import co.istad.springmvcy2.dto.MediaResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MediaService {
    void deleteByName(String name);

    List<MediaResponse> uploadMultiple(List<MultipartFile> files );

    MediaResponse uploadSingle(MultipartFile file);

    MediaResponse getByName(String name);

    List<MediaResponse> getAll();

}
