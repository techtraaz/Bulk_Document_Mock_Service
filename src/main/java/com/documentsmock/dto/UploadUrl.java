package com.documentsmock.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UploadUrl {
    private String url;
    private String method;
}