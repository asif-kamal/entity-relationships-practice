package com.social.media.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class EndUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(mappedBy = "user")
    //@JoinColumn(name = "profile_id")
    private Profile profile;

    @OneToMany(mappedBy = "endUser")
    private List<Post> posts = new ArrayList<>();
}
