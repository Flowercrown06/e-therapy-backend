package az.nexus.etherapybackend.repository;

import az.nexus.etherapybackend.entity.Psychologist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PsychologistRepository extends JpaRepository<Psychologist, Long>, JpaSpecificationExecutor<Psychologist> {

    @Query("SELECT p FROM Psychologist p LEFT JOIN FETCH p.user")
    List<Psychologist> findAllWithUser(); /// N+1 probleminin qarşısını almaq üçün FETCH JOIN istifadə edirik


    @Query("SELECT p FROM Psychologist p LEFT JOIN FETCH p.user WHERE p.id = :id")
    Optional<Psychologist> findByIdWithUser(@Param("id") Long id);
}