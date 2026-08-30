package com.vishwajeet.blog_rest_api.controller;

import com.vishwajeet.blog_rest_api.dtos.CommentDto;
import com.vishwajeet.blog_rest_api.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Comment Resource", description = "CRUD REST APIs for Post Comments")
@RestController
@RequestMapping("/api/v1")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @Operation(summary = "Create Comment REST API", description = "Used to add a comment to a specific post")
    @ApiResponse(responseCode = "201", description = "Http Status 201 CREATED")
    @ApiResponse(responseCode = "404", description = "Http Status 404 Post Not Found")
    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<CommentDto> createComment(@PathVariable(value = "postId") long postId
            ,@Valid @RequestBody CommentDto commentDto){
       return new ResponseEntity<>(commentService.createComment(postId,commentDto), HttpStatus.CREATED);
    }

    @Operation(summary = "Get All Comments By Post ID REST API", description = "Used to fetch all comments associated with a post")
    @ApiResponse(responseCode = "200", description = "Http Status 200 SUCCESS")
    @ApiResponse(responseCode = "404", description = "Http Status 404 Post Not Found")
    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<CommentDto>> getCommentByPostId(@PathVariable(value = "postId") long postId){
        return ResponseEntity.ok(commentService.getCommentsByPostId(postId));
    }

    @Operation(summary = "Get Comment By ID REST API", description = "Used to fetch a single comment belonging to a post")
    @ApiResponse(responseCode = "200", description = "Http Status 200 SUCCESS")
    @ApiResponse(responseCode = "400", description = "Http Status 400 Comment does not belong to post")
    @ApiResponse(responseCode = "404", description = "Http Status 404 Post or Comment Not Found")
    @GetMapping("/posts/{postId}/comments/{commentId}")
    public ResponseEntity<CommentDto> getCommentById(@PathVariable(value = "postId") long postId, @PathVariable(value = "commentId") long commentId){
        return new ResponseEntity<>(commentService.getCommentById(postId,commentId),HttpStatus.OK);
    }

    @Operation(summary = "Update Comment REST API", description = "Used to update an existing comment on a post")
    @ApiResponse(responseCode = "200", description = "Http Status 200 SUCCESS")
    @ApiResponse(responseCode = "400", description = "Http Status 400 Comment does not belong to post")
    @ApiResponse(responseCode = "404", description = "Http Status 404 Post or Comment Not Found")
    @PutMapping("/posts/{postId}/comments/{commentId}")
    public ResponseEntity<CommentDto> updateComment(@PathVariable(value = "postId") long postId,
                                                    @PathVariable(value = "commentId") long commentId
            ,@Valid @RequestBody CommentDto commentDto){
        return new ResponseEntity<>(commentService.updateComment(postId,commentId,commentDto), HttpStatus.OK);
    }

    @Operation(summary = "Delete Comment REST API", description = "Used to delete a comment from a post (ADMIN only)")
    @ApiResponse(responseCode = "200", description = "Http Status 200 SUCCESS")
    @ApiResponse(responseCode = "400", description = "Http Status 400 Comment does not belong to post")
    @ApiResponse(responseCode = "404", description = "Http Status 404 Post or Comment Not Found")
    @SecurityRequirement(name = "Bearer Authentication")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/posts/{postId}/comments/{commentId}")
    public ResponseEntity<String> deleteComment(@PathVariable(value = "postId") long postId,
                                                    @PathVariable(value = "commentId") long commentId){
        commentService.deleteComment(postId,commentId);
        return new ResponseEntity<>("Comment Delete Successfully", HttpStatus.OK);
    }

}
