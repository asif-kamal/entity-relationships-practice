package com.social.media.controllers;

import com.social.media.models.EndUser;
import com.social.media.services.SocialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SocialController {
    @Autowired
    private SocialService socialService;

    @GetMapping("/social/users")
    public ResponseEntity<List<EndUser>> getAllEndUsers() {
        return new ResponseEntity<>(socialService.getAllEndUsers(), HttpStatus.OK);
    }

    @PostMapping("/social/user")
    public ResponseEntity<EndUser> createEndUser() {
        return new ResponseEntity<>(socialService.createEndUser(), HttpStatus.CREATED);
    }
}
