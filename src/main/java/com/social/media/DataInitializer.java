package com.social.media;

import com.social.media.repositories.PostRepository;
import com.social.media.repositories.ProfileRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.social.media.models.Post;
import com.social.media.models.SocialGroup;
import com.social.media.models.Profile;
import com.social.media.models.EndUser;
import com.social.media.repositories.SocialGroupRepository;
import com.social.media.repositories.EndUserRepository;

@Configuration
public class DataInitializer {

    private final EndUserRepository userRepository;
    private final SocialGroupRepository groupRepository;
    private final ProfileRepository profileRepository;
    private final PostRepository postRepository;

    public DataInitializer(EndUserRepository userRepository, SocialGroupRepository groupRepository, ProfileRepository profileRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
        this.profileRepository = profileRepository;
        this.postRepository = postRepository;
    }

    @Bean
    public CommandLineRunner initializeData() {
        return args -> {
            // Create some users
            EndUser user1 = new EndUser();
            EndUser user2 = new EndUser();
            EndUser user3 = new EndUser();

            // Save users to the database
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);

            // Create some groups
            SocialGroup group1 = new SocialGroup();
            SocialGroup group2 = new SocialGroup();

            // Add users to groups
            group1.getUsers().add(user1);
            group1.getUsers().add(user2);

            group2.getUsers().add(user2);
            group2.getUsers().add(user3);

            // Save groups to the database
            groupRepository.save(group1);
            groupRepository.save(group2);

            // Associate users with groups
            user1.getGroups().add(group1);
            user2.getGroups().add(group1);
            user2.getGroups().add(group2);
            user3.getGroups().add(group2);

            // Save users back to database to update associations
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);


            // Create some posts
            Post post1 = new Post();
            Post post2 = new Post();
            Post post3 = new Post();

            // Associate posts with users
            post1.setEndUser(user1);
            post2.setEndUser(user2);
            post3.setEndUser(user3);

            // Save posts to the database (assuming you have a PostRepository)
             postRepository.save(post1);
             postRepository.save(post2);
             postRepository.save(post3);

            // Create some social profiles
            Profile profile1 = new Profile();
            Profile profile2 = new Profile();
            Profile profile3 = new Profile();

            // Associate profiles with users
            profile1.setUser(user1);
            profile2.setUser(user2);
            profile3.setUser(user3);

            // Save profiles to the database (assuming you have a SocialProfileRepository)
            profileRepository.save(profile1);
            profileRepository.save(profile2);
            profileRepository.save(profile3);


            //Fetch types
            System.out.println("Fetching End User");
            userRepository.findById(1L);
        };
    }
}
