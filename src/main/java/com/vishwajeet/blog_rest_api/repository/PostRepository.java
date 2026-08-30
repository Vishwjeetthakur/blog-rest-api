package com.vishwajeet.blog_rest_api.repository;

import com.vishwajeet.blog_rest_api.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post,Long> {
List<Post> findByCategoryId(Long categoryId);
}
