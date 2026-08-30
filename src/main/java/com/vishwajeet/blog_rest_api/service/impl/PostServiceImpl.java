package com.vishwajeet.blog_rest_api.service.impl;

import com.vishwajeet.blog_rest_api.dtos.PostDto;
import com.vishwajeet.blog_rest_api.dtos.PostResponse;
import com.vishwajeet.blog_rest_api.entity.Category;
import com.vishwajeet.blog_rest_api.entity.Post;
import com.vishwajeet.blog_rest_api.exception.ResourceNotFoundException;
import com.vishwajeet.blog_rest_api.repository.CategoryRepository;
import com.vishwajeet.blog_rest_api.repository.PostRepository;
import com.vishwajeet.blog_rest_api.service.PostService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final ModelMapper mapper;
    private final CategoryRepository categoryRepository;

    public PostServiceImpl(PostRepository postRepository, ModelMapper mapper, CategoryRepository categoryRepository) {
        this.postRepository = postRepository;
        this.mapper = mapper;
        this.categoryRepository = categoryRepository;
    }

    @Override
    @Transactional
    public PostDto createPost(PostDto postDto) {
        Category category= categoryRepository.findById(postDto.getCategoryId()).orElseThrow(()->
                new ResourceNotFoundException("Category" ,"id" , postDto.getCategoryId()));

        Post post = postDtoToPost(postDto);
        post.setCategory(category);
        Post newPost = postRepository.save(post);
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

        Category category= categoryRepository.findById(postDto.getCategoryId()).orElseThrow(()->
                new ResourceNotFoundException("Category" ,"id" , postDto.getCategoryId()));

        post.setTitle(postDto.getTitle());
        post.setDescription(postDto.getDescription());
        post.setContent(postDto.getContent());
        post.setCategory(category);

        return postToPostDto(postRepository.save(post));
    }

    @Override
    @Transactional
    public void deletePostById(long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));
        postRepository.delete(post);
    }

    @Override
    public List<PostDto> getPostsByCategory(Long categoryId) {
        Category category= categoryRepository.findById(categoryId).orElseThrow(()->
                new ResourceNotFoundException("Category" ,"id" ,categoryId));

      List<Post> posts=  postRepository.findByCategoryId(categoryId);
     return posts.stream().map(this::postToPostDto).collect(Collectors.toList());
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
