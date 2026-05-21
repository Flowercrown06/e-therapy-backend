package az.nexus.etherapybackend.repository;

import az.nexus.etherapybackend.entity.Blog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Long> {

    /// Həm title həm contentde axtarış edən və kateqoriyaya gore suzen sorgu
    @Query("SELECT b FROM Blog b WHERE " +
            "(:category IS NULL OR b.category = :category) AND " +
            "(:search IS NULL OR LOWER(b.title) LIKE LOWER(CONCAT('%', :search, '%')) " +
            "OR LOWER(b.content) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Blog> searchBlogs(@Param("search") String search, @Param("category") String category, Pageable pageable);
}