package az.nexus.etherapybackend.service;

import az.nexus.etherapybackend.dto.request.BlogRequest;
import az.nexus.etherapybackend.dto.response.BlogResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BlogService {
    BlogResponse createBlog(BlogRequest request);
    BlogResponse updateBlog(Long id, BlogRequest request);
    BlogResponse getBlogById(Long id);
    Page<BlogResponse> getAllBlogs(String search, String category, Pageable pageable);
    void deleteBlog(Long id);
}