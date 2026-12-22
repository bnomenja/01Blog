package blog01.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import blog01.entity.Follow;

public interface FollowRepository extends JpaRepository<Follow, Long>{
    public void deleteByFollowedIdAndFollowerId(Long followedId, Long followerId);
}
