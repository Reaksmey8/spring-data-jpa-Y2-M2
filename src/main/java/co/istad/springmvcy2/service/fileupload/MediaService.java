package co.istad.springmvcy2.service.fileupload;

import co.istad.springmvcy2.dto.fileupload.MediaResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MediaService {

    MediaResponse uploadSingle(MultipartFile file);

    MediaResponse getMediaByName(String name);

    List<MediaResponse> uploadMultiple(List<MultipartFile> files);

    void deleteByName(String name);

}
