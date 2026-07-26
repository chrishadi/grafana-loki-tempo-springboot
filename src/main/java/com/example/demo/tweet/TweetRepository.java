package com.example.demo.tweet;

import com.example.demo.user.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TweetRepository extends CrudRepository<Tweet, UUID> {

    List<Tweet> findAllByUser(User user);

    List<Tweet> findAllByOrderByCreatedAtAsc();
}
