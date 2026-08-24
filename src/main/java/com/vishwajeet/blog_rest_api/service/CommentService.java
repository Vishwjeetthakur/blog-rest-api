package com.vishwajeet.blog_rest_api.service;

import com.vishwajeet.blog_rest_api.dtos.CommentDto;

import java.util.List;

public interface CommentService {
    CommentDto createComment(long postId,CommentDto commentDto);

    List<CommentDto> getCommentsByPostId(long postId);
    CommentDto getCommentById(long postId,long commentId);
    CommentDto updateComment(long postId,long commentId,CommentDto commentDto);
    void deleteComment(long postId,long commentId);
}
