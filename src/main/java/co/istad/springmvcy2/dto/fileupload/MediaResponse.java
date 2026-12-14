package co.istad.springmvcy2.dto.fileupload;

import lombok.Builder;

@Builder
public record MediaResponse(
        String name,
        String contentType,
        Long size,
        String url
) {
}
