package com.example.demo.tweet;

import com.example.demo.user.User;
import com.example.demo.user.UserNotFoundException;
import com.example.demo.user.UserService;
import io.opentelemetry.instrumentation.annotations.WithSpan;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TweetService {

    private final UserService userService;
    private final TweetRepository tweetRepository;

    @WithSpan
    public Tweet createTweet(String username, TweetCreateDto tweetCreateDto) throws UserNotFoundException {
        User user = userService.getUser(username);

        log.info("Creating tweet for user \"{}\": {}", username, tweetCreateDto);
        Tweet tweet = Tweet.builder().user(user).tweet(tweetCreateDto.tweet()).build();
        return tweetRepository.save(tweet);
    }

    @WithSpan
    public List<String> getUserTweets(String username) throws UserNotFoundException {
        User user = userService.getUser(username);

        log.info("Retrieving tweets for user: {}", username);
        return tweetRepository.findAllByUser(user).stream().map(Tweet::getTweet).toList();
    }

    @WithSpan
    public List<UserTweetDto> getAllTweets() {
        log.info("Retrieving tweets for all users");
        List<Tweet> tweets = tweetRepository.findAllByOrderByCreatedAtAsc();

        return tweets.stream()
                .map(tweet -> new UserTweetDto(
                        tweet.getUser().getUsername(),
                        tweet.getTweet()))
                .toList();
    }
}
