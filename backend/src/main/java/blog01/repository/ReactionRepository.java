package blog01.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import blog01.entity.Reaction;

public interface ReactionRepository extends JpaRepository<Reaction, Long> {
    Long deleteByPostIdAndReactorId(Long postId, Long reactorId);
}
