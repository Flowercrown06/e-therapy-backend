package az.nexus.etherapybackend.service.impl;

import az.nexus.etherapybackend.dto.request.BlogRequest;
import az.nexus.etherapybackend.dto.response.BlogResponse;
import az.nexus.etherapybackend.entity.Blog;
import az.nexus.etherapybackend.exception.ResourceNotFoundException;
import az.nexus.etherapybackend.mapper.BlogMapper;
import az.nexus.etherapybackend.repository.BlogRepository;
import az.nexus.etherapybackend.service.BlogService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class BlogServiceImpl implements BlogService {

    private final BlogRepository blogRepository;
    private final BlogMapper blogMapper;

    @Override
    @Transactional
    public BlogResponse createBlog(BlogRequest request) {
        log.info("Creating a new blog post titled: {}", request.title());
        Blog blog = blogMapper.toEntity(request);
        blog.setCreatedAt(LocalDateTime.now());

        Blog saved = blogRepository.save(blog);
        return blogMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public BlogResponse updateBlog(Long id, BlogRequest request) {
        log.info("Updating blog post ID: {}", id);
        Blog blog = blogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Blog post not found with ID: " + id));

        blogMapper.updateEntityFromRequest(request, blog);
        Blog updated = blogRepository.save(blog);
        return blogMapper.toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public BlogResponse getBlogById(Long id) {
        log.info("Fetching blog post ID: {}", id);
        return blogRepository.findById(id)
                .map(blogMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Blog post not found with ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BlogResponse> getAllBlogs(String search, String category, Pageable pageable) {
        log.info("Fetching paged blogs with search: '{}' and category: '{}'", search, category);


        Page<Blog> blogPage = blogRepository.searchBlogs(search, category, pageable);

        return blogPage.map(blogMapper::toResponse);
    }

    @Override
    @Transactional
    public void deleteBlog(Long id) {
        log.warn("Deleting blog post ID: {}", id);
        if (!blogRepository.existsById(id)) {
            throw new ResourceNotFoundException("Blog post not found with ID: " + id);
        }
        blogRepository.deleteById(id);
    }
}