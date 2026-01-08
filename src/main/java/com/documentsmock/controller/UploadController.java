package com.documentsmock.controller;


import com.documentsmock.dto.UploadResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/uploads")
public class UploadController {

    @PutMapping(value = "/{id}" , consumes = MediaType.ALL_VALUE)
    public UploadResponse upload(
            @PathVariable String id,
            @RequestHeader("Authorization") String authHeader,
            @RequestBody byte[] content
    ) {

        return new UploadResponse(
                "DOC-" + id,
                "UPLOADED"
        );
    }

}
