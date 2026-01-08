package com.documentsmock.controller;

import com.documentsmock.dto.UploadUrl;
import com.documentsmock.dto.UploadUrlsResponse;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/cards")
public class UploadUrlController {

    @PostMapping("/{cardId}/upload-urls")
    public UploadUrlsResponse uploadUrls
            (  @PathVariable String cardId,
               @RequestBody Map<String, Integer> request)
    {
        int count = request.get("count");
        List<UploadUrl> uploadUrls = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            uploadUrls.add(new UploadUrl(
                    "http://localhost:8089/api/uploads/" + UUID.randomUUID(),
                    "PUT"
            ));
        }

        return new UploadUrlsResponse(uploadUrls);

    }

}
