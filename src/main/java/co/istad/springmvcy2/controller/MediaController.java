package co.istad.springmvcy2.controller;

import co.istad.springmvcy2.dto.MediaResponse;
import co.istad.springmvcy2.service.fileupload.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/medias")
public class MediaController {

    private final MediaService mediaService;

    @DeleteMapping("/{name}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFileByName(@PathVariable String name){
        mediaService.deleteByName(name);
    }

    @PostMapping(
            value = "/multiple",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    @ResponseStatus(HttpStatus.CREATED)
    public List<MediaResponse> uploadMultipleFiles(
            @RequestPart("files")List<MultipartFile> files
            ){
        return mediaService.uploadMultiple(files);
    }


    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public MediaResponse uploadSingleFile(
            @RequestPart("file") MultipartFile file){
        return mediaService.uploadSingle(file);
    }

    @GetMapping("/{name}")
    public MediaResponse getFileByName(@PathVariable String name){
        return mediaService.getByName(name);
    }

    @GetMapping
    public List<MediaResponse> getAllFiles(){
        return mediaService.getAll();
    }


}
