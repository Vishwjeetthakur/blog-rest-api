package com.vishwajeet.blog_rest_api.service.impl;

import com.vishwajeet.blog_rest_api.dtos.PostDto;
import com.vishwajeet.blog_rest_api.dtos.PostResponse;
import com.vishwajeet.blog_rest_api.entity.Post;
import com.vishwajeet.blog_rest_api.exception.ResourceNotFoundException;
import com.vishwajeet.blog_rest_api.repository.PostRepository;
import com.vishwajeet.blog_rest_api.service.PostService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final ModelMapper mapper;

    public PostServiceImpl(PostRepository postRepository, ModelMapper mapper) {
        this.postRepository = postRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public PostDto createPost(PostDto postDto) {
        Post newPost = postRepository.save(postDtoToPost(postDto));
        return postToPostDto(newPost);
    }

    @Override
    public PostResponse getAllPost(int pageNo, int pageSize,String sortBy,String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        Page<Post> post = postRepository.findAll(pageable);

        List<Post> postList = post.getContent();

        List<PostDto> content= postList.stream()
                .map(this::postToPostDto)
                .toList();
        PostResponse postResponse = new PostResponse();
        postResponse.setContent(content);
        postResponse.setPageNo(post.getNumber());
        postResponse.setPageSize(post.getSize());
        postResponse.setTotalElements(post.getTotalElements());
        postResponse.setTotalPages(post.getTotalPages());
        postResponse.setLast(post.isLast());

        return postResponse;
    }
    @Override
    public PostDto getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));
        return postToPostDto(post);
    }

    @Override
    @Transactional
    public PostDto updatePost(PostDto postDto, Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));

        post.setTitle(postDto.getTitle());
        post.setDescription(postDto.getDescription());
        post.setContent(postDto.getContent());

        return postToPostDto(postRepository.save(post));
    }

    @Override
    @Transactional
    public void deletePostById(long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));
        postRepository.delete(post);
    }

    private Post postDtoToPost(PostDto postDto) {

        Post post = mapper.map(postDto,Post.class);

      /*  Post post = new Post();
        post.setTitle(postDto.getTitle());
        post.setDescription(postDto.getDescription());
        post.setContent(postDto.getContent())*/;
        return post;
    }

    private PostDto postToPostDto(Post post) {

        PostDto postDto = mapper.map(post,PostDto.class);
       /* PostDto postDto = new PostDto();
        postDto.setId(post.getId());
        postDto.setTitle(post.getTitle());
        postDto.setDescription(post.getDescription());
        postDto.setContent(post.getContent());*/
        return postDto;
    }
}
