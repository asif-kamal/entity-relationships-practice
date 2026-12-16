package com.social.media.controllers;

import com.social.media.models.EndUser;
import com.social.media.services.SocialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SocialController {
    @Autowired
    private SocialService socialService;

    @GetMapping("/social/users")
    public ResponseEntity<List<EndUser>> getAllEndUsers() {
        return new ResponseEntity<>(socialService.getAllEndUsers(), HttpStatus.OK);
    }

    @PostMapping("/social/users")
    public ResponseEntity<EndUser> createEndUser(@RequestBody EndUser endUser) {
        return new ResponseEntity<>(socialService.createEndUser(endUser), HttpStatus.CREATED);
    }

    @DeleteMapping("/social/users/{userId}")
    public ResponseEntity<String> deleteEndUser(@PathVariable Long userId) {
        socialService.deleteEndUser(userId);
        return new ResponseEntity<>("Deleted successfully", HttpStatus.OK);
    }
}
