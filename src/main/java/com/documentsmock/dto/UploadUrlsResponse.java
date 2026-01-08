package com.documentsmock.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class UploadUrlsResponse {

    private List<UploadUrl> uploadUrls;

}
