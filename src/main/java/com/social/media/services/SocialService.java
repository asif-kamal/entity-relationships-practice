package com.social.media.services;

import com.social.media.models.EndUser;
import com.social.media.models.Profile;
import com.social.media.repositories.EndUserRepository;
import com.social.media.repositories.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SocialService {
    @Autowired
    private EndUserRepository endUserRepository;

    public List<EndUser> getAllEndUsers() {
        return endUserRepository.findAll();
    }

    public EndUser createEndUser(EndUser endUser) {
        endUser.setId(null);// never trust a client-supplied id on create
        return endUserRepository.save(endUser);
    }

    public EndUser deleteEndUser(Long id) {
        EndUser endUser = endUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        endUserRepository.delete(endUser);
        return endUser;
    }
}
