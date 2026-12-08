package com.social.media.models;

import jakarta.persistence.*;

@Entity
public class EndUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(mappedBy = "user")
    //@JoinColumn(name = "profile_id")
    private Profile profile;
}
