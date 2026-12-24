package blog01.dto;

import java.time.Instant;

public record UserProfile(
    Long id,
    String username,
    String avatarUrl,
    Instant createdAt,
    boolean followed,
    long followerCount,
    long followedCount
) {}