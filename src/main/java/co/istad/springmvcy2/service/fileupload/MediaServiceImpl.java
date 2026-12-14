package co.istad.springmvcy2.service.fileupload;

import co.istad.springmvcy2.dto.fileupload.MediaResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class MediaServiceImpl implements MediaService{

    @Value("${media.client-url}")
    private String clientUrl;

    @Value("${media.location}")
    private String mediaLocation;

    @Value("${media.base-url}")
    private String baseUrl;

    @Override
    public void deleteByName(String name) {

       try {
           Path uploadPath = Path.of(mediaLocation).toAbsolutePath().normalize();

           Path target = uploadPath.resolve(name);

           if (Files.notExists(target)){
               throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                       "Media with name " + name + " not found");
           }

           Files.delete(target);

       } catch (IOException e){
           throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unable to delete media");
       }

    }

    @Override
    public List<MediaResponse> uploadMultiple(List<MultipartFile> files) {

        List<MediaResponse> mediaResponses = new ArrayList<>();

        files.forEach( file -> {
                mediaResponses.add(
                    this.uploadSingle(file)
                );
            }
        );


        return mediaResponses;
    }

    // validate upload (only jpeg and png)
    private static final Set<String> ALLOWED_TYPES =Set.of("image/jpeg", "image/png");

    @Override
    public MediaResponse uploadSingle(MultipartFile file) {

        try {
            // only jpeg and png
            if (!ALLOWED_TYPES.contains(file.getContentType())){
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                        "Accept only JPEG AND PNG");
            }

            // TODO:
            // 1, Extract extension
            String extension = StringUtils.getFilenameExtension(
                    file.getOriginalFilename()
            );
            // 2. Generate newFileName
            String newName = UUID.randomUUID() + "." + extension;
            // 3, Define or Copy mediaLocation
            Path uploadPath = Path.of(mediaLocation)
                    .toAbsolutePath().normalize();
            // ensure file exist
            Files.createDirectories(uploadPath);

            Path target = uploadPath.resolve(newName);

            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
//            file.transferTo(target);   // save file

            return MediaResponse.builder()
                    .name(newName)
                    .size(Files.size(target))
                    .contentType(Files.probeContentType(target))
                    .url(
                            baseUrl + clientUrl + "/" + newName
                    )
                    .build();
        } catch (IOException e){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unable to upload file");
        }
    }

    @Override
    public MediaResponse getMediaByName(String name) {

        try {
            // TODO:
            // find mediaLocation
            // Java fileIO : Path
            Path uploadPath = Path.of(mediaLocation)
                    .toAbsolutePath().normalize();
            // define target name
            Path target = uploadPath.resolve(name);

            String contentType = Files.probeContentType(target);
            long size = Files.size(target);

            return MediaResponse.builder()
                    .name(name)
                    .contentType(contentType)
                    .size(size)
                    .url(
                            baseUrl + clientUrl + "/" + target.getFileName()
                    )
                    .build();
        } catch (IOException e){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unable to get media");
        }

    }
}
