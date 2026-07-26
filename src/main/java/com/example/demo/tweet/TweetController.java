package com.example.demo.tweet;

import com.example.demo.user.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class TweetController {

    private final TweetService tweetService;

    @PostMapping("/api/users/{username}/tweets")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Tweet> createTweet(@PathVariable String username,
                                             @RequestBody TweetCreateDto tweetCreateDto) throws UserNotFoundException {
        Tweet tweet = tweetService.createTweet(username, tweetCreateDto);
        return new ResponseEntity<>(tweet, HttpStatus.CREATED);
    }

    @GetMapping("/api/users/{username}/tweets")
    @ResponseStatus(HttpStatus.OK)
    public List<String> getUserTweets(@PathVariable String username) throws UserNotFoundException {
        return tweetService.getUserTweets(username);
    }

    @GetMapping("/api/tweets")
    @ResponseStatus(HttpStatus.OK)
    public List<UserTweetDto> getAllTweets() {
        return tweetService.getAllTweets();
    }
}
