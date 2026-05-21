package az.nexus.etherapybackend.repository;

import az.nexus.etherapybackend.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByPsychologistId(Long psychologistId);

    @Query("SELECT AVG(r.starCount) FROM Review r WHERE r.psychologist.id = :psychologistId")
    Double getAverageRatingByPsychologistId(@Param("psychologistId") Long psychologistId);
}