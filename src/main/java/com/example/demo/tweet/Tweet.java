package com.example.demo.tweet;

import com.example.demo.user.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Tweet {

    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "user_uuid")
    private User user;

    @Column(nullable = false)
    private String tweet;

    @CreationTimestamp
    @Column(nullable = false)
    private Instant createdAt;
}
