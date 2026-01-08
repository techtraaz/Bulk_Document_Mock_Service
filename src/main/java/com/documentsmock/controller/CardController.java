package com.documentsmock.controller;


import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/cards")
@Slf4j
public class CardController {

    @PostMapping
    public void createCard(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody Map<String, String> request
    ) {
        log.info("Card created/validated: {}", request.get("cardId"));
    }
}