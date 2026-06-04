package com.tinyURL.tinyURL.controller;

import com.tinyURL.tinyURL.dto.RequestDto;
import com.tinyURL.tinyURL.dto.ResponseDto;
import com.tinyURL.tinyURL.repository.tinyURLrepository;
import com.tinyURL.tinyURL.service.tinyURLservice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.tinyURL.tinyURL.entity.tinyURLEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.*;
@RestController
@RequestMapping("/api/v1")
public class tinyURLController {
    private final tinyURLservice urLservice;
    public tinyURLController(tinyURLservice urLservice) {
        this.urLservice = urLservice;
    }
    @PostMapping("/shorten")
    public ResponseEntity<ResponseDto> createshortURL(@RequestBody RequestDto requestDto){
        ResponseDto responseDto = urLservice.getShortCode(requestDto);
        return ResponseEntity.ok(responseDto);
    }
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> toLongURL(@PathVariable("shortCode") String shortCode){

        tinyURLEntity urlEntity = urLservice.getOriginalUrl(shortCode);
        if (urlEntity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(urlEntity.getLongURL()))
                .build();
    }
}
