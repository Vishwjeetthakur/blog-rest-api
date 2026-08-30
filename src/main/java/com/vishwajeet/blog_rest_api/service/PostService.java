package com.vishwajeet.blog_rest_api.service;

import com.vishwajeet.blog_rest_api.dtos.PostDto;
import com.vishwajeet.blog_rest_api.dtos.PostResponse;
import jdk.dynalink.linker.LinkerServices;

import java.util.List;

public interface PostService {

    PostDto createPost(PostDto postDto);

PostResponse getAllPost(int pageNo, int pageSize, String sortBy, String sortDir);

    PostDto getPostById(Long id);

    PostDto updatePost(PostDto postDto, Long id);

    void deletePostById(long id);

    List<PostDto> getPostsByCategory(Long categoryId);


}
