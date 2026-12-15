# File Upload Study Notes (`spring-mvc-Y2`)

These notes trace the **File Upload (Media)** feature directly from your codebase so you can quickly review how configuration, routing, storage, and DTOs fit together.

---

## 1. Files Involved

| Layer | File | Purpose |
| :--- | :--- | :--- |
| Config | `src/main/resources/application.yaml` | Multipart size limits, upload folder path, and URL settings |
| Static Resource Config | `src/main/java/co/istad/springmvcy2/config/WebConfig.java` | Exposes saved files at `/media/**` |
| Security | `src/main/java/co/istad/springmvcy2/security/SecurityConfig.java` | Allows public read access to `/media/**` and requires login for `/api/v1/medias/**` |
| Controller | `src/main/java/co/istad/springmvcy2/controller/fileupload/MediaController.java` | Handles HTTP requests (`POST`, `GET`, `DELETE`) |
| Service Interface | `src/main/java/co/istad/springmvcy2/service/fileupload/MediaService.java` | Defines the media operations contract |
| Service Implementation | `src/main/java/co/istad/springmvcy2/service/fileupload/MediaServiceImpl.java` | Validates, saves, reads, and deletes files on disk |
| Response DTO | `src/main/java/co/istad/springmvcy2/dto/fileupload/MediaResponse.java` | Shapes the JSON response returned to the client |
| Exception Handler | `src/main/java/co/istad/springmvcy2/exception/GlobalHandlerException.java` | Formats `ResponseStatusException` into `RestErrorResponse` JSON |

---

## 2. Configuration Overview (`application.yaml`)

Your upload settings live in `src/main/resources/application.yaml`:

```yaml
server:
  port: 7890
...
# config sizeFile
  servlet:
    multipart:
      max-file-size: 5MB
      max-request-size: 10MB
...
#    file upload
media:
  location: C:/Users/Reaksmey/Documents/ISTAD Y2/Backend-dev/spring-mvc-Y2/uploads
  client-url: /media
  base-url: http://localhost:7890
```

### What Each Property Does

- **`server.port` (`7890`)**: Runs the Spring Boot app on port `7890`.
- **`spring.servlet.multipart.max-file-size` (`5MB`)**: Maximum size allowed for a **single** uploaded `MultipartFile`.
- **`spring.servlet.multipart.max-request-size` (`10MB`)**: Maximum total size for the **entire HTTP multipart request** (important for `uploadMultiple` when uploading several files at once).
- **`media.location`**: The local directory on disk where uploaded files are saved. Injected via `@Value("${media.location}")` in `MediaServiceImpl` and `WebConfig`.
- **`media.client-url` (`/media`)**: The URL path prefix used when building the public file URL (`baseUrl + clientUrl + "/" + newName`).
- **`media.base-url` (`http://localhost:7890`)**: The scheme + host + port prepended to form a full clickable URL in `MediaResponse.url()`.

---

## 3. Step-by-Step Code Flow

### A. Single File Upload (`POST /api/v1/medias`)

```text
Client (multipart/form-data, key="file")
  │
  ▼
SecurityConfig (apiSecurity)
  └─ Requires HTTP Basic authentication for /api/v1/medias
  │
  ▼
MediaController.uploadSingle(@RequestPart("file") MultipartFile file)
  └─ Returns 201 CREATED -> calls mediaService.uploadSingle(file)
  │
  ▼
MediaServiceImpl.uploadSingle(MultipartFile file)
  ├─ 1. Check ALLOWED_TYPES ("image/jpeg", "image/png") against file.getContentType()
  ├─ 2. Extract extension via StringUtils.getFilenameExtension(file.getOriginalFilename())
  ├─ 3. Generate unique name: UUID.randomUUID() + "." + extension
  ├─ 4. Resolve uploadPath = Path.of(mediaLocation).toAbsolutePath().normalize()
  ├─ 5. Create folder if missing: Files.createDirectories(uploadPath)
  ├─ 6. Resolve target = uploadPath.resolve(newName)
  ├─ 7. Copy bytes to disk: Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING)
  └─ 8. Build MediaResponse (name, size, contentType, url)
  │
  ▼
JSON Response (201 Created)
  {
    "name": "<uuid>.png",
    "contentType": "image/png",
    "size": 12345,
    "url": "http://localhost:7890/media/<uuid>.png"
  }
```

### B. Multiple File Upload (`POST /api/v1/medias/multiple`)

1. Client sends `multipart/form-data` with key `"files"`.
2. `MediaController.uploadMultiple(@RequestPart("files") List<MultipartFile> files)` returns `201 CREATED`.
3. `MediaServiceImpl.uploadMultiple(files)` loops through `files`, calls `this.uploadSingle(file)` for each file, collects the results into `List<MediaResponse>`, and returns the list.

### C. Get Media Metadata (`GET /api/v1/medias/{name}`)

1. `MediaController.getMediaByName(@PathVariable String name)` delegates to `mediaService.getMediaByName(name)`.
2. `MediaServiceImpl.getMediaByName(name)` resolves `target = uploadPath.resolve(name)`, reads `Files.probeContentType(target)` and `Files.size(target)`, and returns a `MediaResponse` with `url = baseUrl + clientUrl + "/" + target.getFileName()`.

### D. Delete Media (`DELETE /api/v1/medias/{name}`)

1. `MediaController.deleteByName(@PathVariable String name)` returns `204 NO_CONTENT`.
2. `MediaServiceImpl.deleteByName(name)` resolves `target = uploadPath.resolve(name)`.
3. If `Files.notExists(target)`, it throws `ResponseStatusException(HttpStatus.NOT_FOUND, "Media with name " + name + " not found")` (caught by `GlobalHandlerException.handlerResponseException`).
4. Otherwise it calls `Files.delete(target)`.

### E. Viewing the Uploaded File in a Browser (`GET /media/{name}`)

1. `SecurityConfig` permits `/media/**` with `.permitAll()`, so no login is needed to view the image.
2. `WebConfig.addResourceHandlers` maps `/media/**` to `"file:" + mediaLocation` so Spring serves the file directly from your `uploads` folder.

---

## 4. Role of Each Layer (With Real Project Code)

### 1. DTO (`MediaResponse`)
Why it exists: Instead of returning raw strings or exposing internal filesystem paths like `C:/Users/.../uploads`, `MediaResponse` gives the frontend a clean, predictable JSON object (`name`, `contentType`, `size`, `url`).

```java
@Builder
public record MediaResponse(
        String name,
        String contentType,
        Long size,
        String url
) {
}
```

### 2. Controller (`MediaController`)
Why it exists: Handles HTTP concerns only—URL routing (`/api/v1/medias`), `multipart/form-data` binding (`@RequestPart`), path variables (`@PathVariable`), and HTTP status codes (`@ResponseStatus`). It contains zero file I/O logic.

```java
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/medias")
public class MediaController {

    private final MediaService mediaService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public MediaResponse uploadSingle(
            @RequestPart("file") MultipartFile file
            ){
        return mediaService.uploadSingle(file);
    }

    @PostMapping(
            value = "/multiple",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public List<MediaResponse> uploadMultiple(
            @RequestPart("files") List<MultipartFile> files
    ){
        return mediaService.uploadMultiple(files);
    }
}
```

### 3. Service (`MediaService` & `MediaServiceImpl`)
Why it exists: Keeps business rules and file storage details (`UUID` renaming, type checking, `java.nio.file.Files` operations, URL construction) behind an interface (`MediaService`) so the controller stays thin and storage could later be swapped (e.g., to S3/MinIO) without changing `MediaController`.

```java
private static final Set<String> ALLOWED_TYPES = Set.of("image/jpeg", "image/png");

@Override
public MediaResponse uploadSingle(MultipartFile file) {
    try {
        if (!ALLOWED_TYPES.contains(file.getContentType())){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Accept only JPEG AND PNG");
        }

        String extension = StringUtils.getFilenameExtension(
                file.getOriginalFilename()
        );
        String newName = UUID.randomUUID() + "." + extension;

        Path uploadPath = Path.of(mediaLocation)
                .toAbsolutePath().normalize();
        Files.createDirectories(uploadPath);

        Path target = uploadPath.resolve(newName);
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

        return MediaResponse.builder()
                .name(newName)
                .size(Files.size(target))
                .contentType(Files.probeContentType(target))
                .url(baseUrl + clientUrl + "/" + newName)
                .build();
    } catch (IOException e){
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unable to upload file");
    }
}
```

---

## 5. Code Review: Consistency, Bugs & Improvements

Your structure cleanly follows the same Controller -> Service interface -> ServiceImpl -> Record DTO pattern used in `product`, `category`, and `user`. However, checking all related files revealed several bugs and improvements to fix:

### Bugs to Fix

1. **Missing trailing `/` in `WebConfig.addResourceHandlers` (Static URLs will fail with 404)**
   - In `WebConfig.java`:
     ```java
     registry.addResourceHandler("/media/**")
             .addResourceLocations("file:" + mediaLocation);
     ```
   - `media.location` in `application.yaml` has no trailing slash (`.../uploads`). Spring's `addResourceLocations` requires a trailing `/` for directories (e.g., `"file:" + mediaLocation + "/"`), otherwise `/media/<name>` will not serve files properly.
   - Also in `WebConfig.java`, `clientUrl` is injected with `@Value("${media.client-url}")` but never used (line 19 hardcodes `"/media/**"`). Use `clientUrl + "/**"`.

2. **Wrong HTTP status code on invalid file type in `MediaServiceImpl.uploadSingle`**
   - Line 79 throws `HttpStatus.INTERNAL_SERVER_ERROR` (`500`) for `"Accept only JPEG AND PNG"`.
   - Invalid client input should return `HttpStatus.BAD_REQUEST` (`400`) or `HttpStatus.UNSUPPORTED_MEDIA_TYPE` (`415`), consistent with how `ProductServiceImpl` returns 4xx errors for business/validation rules.

3. **Missing `404` check in `MediaServiceImpl.getMediaByName`**
   - `deleteByName` checks `if (Files.notExists(target))` and throws `HttpStatus.NOT_FOUND`.
   - `getMediaByName` skips this check, so a missing file throws `NoSuchFileException` at `Files.size(target)`, gets caught by `catch (IOException e)`, and returns `500 INTERNAL_SERVER_ERROR` instead of `404 NOT_FOUND`.

4. **Path traversal risk in `getMediaByName` and `deleteByName`**
   - `Path target = uploadPath.resolve(name);` does not normalize or verify that `target` stays inside `uploadPath`.
   - Fix by normalizing and validating:
     ```java
     Path target = uploadPath.resolve(name).normalize();
     if (!target.startsWith(uploadPath)) {
         throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid file name");
     }
     ```

### Missing Validations & Edge Cases

5. **Empty file & null extension checks in `uploadSingle`**
   - Add `if (file == null || file.isEmpty())` -> throw `400 BAD_REQUEST`.
   - `StringUtils.getFilenameExtension(file.getOriginalFilename())` returns `null` if a filename has no extension, creating a file named `<uuid>.null`. Validate that `extension` is non-blank (or derive it from `contentType`).
   - Remember `file.getContentType()` comes from the client header and can be `null` or spoofed; `Files.probeContentType(target)` can also return `null` depending on OS, so consider falling back to `file.getContentType()`.

6. **Partial uploads in `uploadMultiple`**
   - No check if `files` is `null` or empty.
   - If file #1 succeeds and file #2 fails type validation, file #1 stays orphaned on disk while the request returns an error. Validating all files before saving (or rolling back saved files on failure) keeps storage clean.

7. **Oversized file errors bypass `GlobalHandlerException`**
   - `application.yaml` sets `max-file-size: 5MB` and `max-request-size: 10MB`, but `GlobalHandlerException` only handles `ResponseStatusException` and `MethodArgumentNotValidException`. Adding `@ExceptionHandler(MaxUploadSizeExceededException.class)` will return a clean `RestErrorResponse` (`413 PAYLOAD_TOO_LARGE`) instead of Spring's default error body.

### Style & Consistency Improvements

8. **`application.yaml` formatting & portability**
   - `media:` is correctly a root-level property, but `#    file upload` on line 28 is indented under `spring:`, which looks visually misleading.
   - `media.location` hardcodes your local Windows user path (`C:/Users/Reaksmey/.../uploads`). Using a relative path or env fallback like `${MEDIA_LOCATION:uploads}` makes the project portable for teammates.

9. **Minor code cleanups**
   - `MediaServiceImpl.java` imports `lombok.RequiredArgsConstructor` on line 4 but never uses it.
   - Move `ALLOWED_TYPES` to the top of `MediaServiceImpl` alongside the other fields instead of between methods (line 71).
   - `MediaController` uses leading slashes in `@GetMapping("/{name}")` and `@DeleteMapping("/{name}")`, while `ProductController`, `CategoryController`, and `UserController` omit them (`"{id}"`). Both work, though matching one style keeps controllers uniform.
   - **Security check**: In `SecurityConfig`, `/api/v1/medias/**` falls under `.anyRequest().authenticated()`, so **any** authenticated user can call `DELETE /api/v1/medias/{name}` (whereas product/category mutations require `ADMIN`). Decide whether `DELETE /api/v1/medias/{name}` should also require `ADMIN` or ownership checks.
