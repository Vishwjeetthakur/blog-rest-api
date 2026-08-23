package com.vishwajeet.blog_rest_api.service;

import com.vishwajeet.blog_rest_api.dtos.PostDto;

import java.util.List;

public interface PostService {

    PostDto createPost(PostDto postDto);

    List<PostDto> getAllPost(int pageNo, int pageSize);

    PostDto getPostById(Long id);

    PostDto updatePost(PostDto postDto, Long id);

    void deletePostById(long id);


}
