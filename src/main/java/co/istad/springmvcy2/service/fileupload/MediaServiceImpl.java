package co.istad.springmvcy2.service.fileupload;

import co.istad.springmvcy2.dto.MediaResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class MediaServiceImpl implements MediaService{

    @Value("${media.location}")
    private String mediaLocation;
    @Value("${media.client-url}")
    private String clientUrl;
    @Value("${media.base-url}")
    private String baseUrl;

    @Override
    public List<MediaResponse> getAll() {

        Path uploadPath = Path.of(mediaLocation)
                .toAbsolutePath()
                .normalize();

        if (Files.notExists(uploadPath)) {
            return List.of();
        }

        List<MediaResponse> mediaResponses = new ArrayList<>();

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(uploadPath)) {
            for (Path target : stream) {
                if (Files.isRegularFile(target)) {
                    String name = target.getFileName().toString();
                    mediaResponses.add(MediaResponse.builder()
                            .name(name)
                            .contentType(Files.probeContentType(target))
                            .size(Files.size(target))
                            .url(baseUrl + clientUrl + "/" + name)
                            .build());
                }
            }
            return mediaResponses;
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Unable to get all media");
        }
    }

    @Override
    public void deleteByName(String name) {
        try {
            Path uploadPath = Path.of(mediaLocation).toAbsolutePath().normalize();
            Path target = uploadPath.resolve(name);

            if (Files.notExists(target)){
                throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "File with name: " + name + " not found");
            }

            Files.delete(target);
        } catch (IOException e){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"Unable to delete file");

        }
    }

    @Override
    public List<MediaResponse> uploadMultiple(List<MultipartFile> files) {
        // empty array
        List<MediaResponse> mediaResponses = new ArrayList<>();

        files.forEach(file ->
                mediaResponses.add(uploadSingle(file)));
        // add uploadSingle(file)
        return mediaResponses;
    }

    private static final Set<String> ALLOW_TYPES = Set.of("image/jpeg", "image/png");
    @Override
    public MediaResponse uploadSingle(MultipartFile file) {
        try {
            // VALIDATE Accept only extension (JPEG, PNG)
            if (!ALLOW_TYPES.contains(file.getContentType())){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Accept only /jpeg and / png");
            }
            // TODO:
            // extract extension
            String extension = StringUtils.getFilenameExtension(file.getOriginalFilename());
            // generate newName
            String newName = UUID.randomUUID() + "." + extension;
            // flow like getByName
            Path uploadPath = Path.of(mediaLocation)
                    .toAbsolutePath().normalize();
            // ensure upload folder exist
            Files.createDirectories(uploadPath);
            Path target = uploadPath.resolve(newName);
            // save file
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

            return MediaResponse.builder()
                    .name(newName)
                    .contentType(Files.probeContentType(target))
                    .size(Files.size(target))
                    .url(
                            baseUrl + clientUrl + "/" + newName
                    )
                    .build();
        } catch (IOException e){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Unable to upload single file");
        }

    }

    @Override
    public MediaResponse getByName(String name) {

        try {

            Path uploadPath = Path.of(mediaLocation)
                    .toAbsolutePath().normalize();

            Path target = uploadPath.resolve(name);

            if (Files.notExists(target)){
                throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Media with name: " + name + " not found");
            }

            String contentType = Files.probeContentType(target);
            Long size = Files.size(target);
            return MediaResponse.builder()
                    .name(name)
                    .contentType(contentType)
                    .size(size)
                    .url(
                            baseUrl + clientUrl + "/" + name
                    )
                    .build();
        } catch (IOException e){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Unable to get media");
        }

    }
}
