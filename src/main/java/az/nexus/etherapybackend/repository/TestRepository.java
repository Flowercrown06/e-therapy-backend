
package az.nexus.etherapybackend.repository;

import az.nexus.etherapybackend.entity.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface TestRepository extends JpaRepository<Test, Long> {

    @Query("SELECT t FROM Test t " +
            "LEFT JOIN FETCH t.questions q " +
            "LEFT JOIN FETCH q.answers " +
            "WHERE t.id = :id")
    Optional<Test> findByIdWithQuestionsAndAnswers(@Param("id") Long id);
}