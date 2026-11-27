package com.roshan.portfolio.blog.Controller;

import com.roshan.portfolio.blog.Service.BlogService;
import com.roshan.portfolio.blog.entity.Blog;
import com.roshan.portfolio.blog.dto.response.BlogResponse;
import com.roshan.portfolio.blog.mapper.BlogMapper;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @GetMapping
    public Page<BlogResponse> getAllBlogs(
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        return blogService.getAllBlogs(pageable)
                .map(BlogMapper::toResponse);
    }

    @GetMapping("/{id}")
    public BlogResponse getBlogById(@PathVariable Long id) {
        return BlogMapper.toResponse(
                blogService.getBlogById(id)
        );
    }

    @PostMapping
    public ResponseEntity<BlogResponse> createBlog(
            @RequestBody Blog blog) {

        BlogResponse response = BlogMapper.toResponse(
                blogService.saveBlog(blog)
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}")
    public BlogResponse updateBlog(
            @PathVariable Long id,
            @RequestBody Blog blog) {

        return BlogMapper.toResponse(
                blogService.updateBlog(id, blog)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBlog(
            @PathVariable Long id) {

        blogService.deleteBlog(id);
        return ResponseEntity.noContent().build();
    }
}