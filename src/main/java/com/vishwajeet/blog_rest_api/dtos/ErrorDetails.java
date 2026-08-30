package com.vishwajeet.blog_rest_api.dtos;


import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Date;

@Schema(description = "Standard Error Response Structure")
public class ErrorDetails {
    @Schema(description = "Timestamp when the error occurred", example = "2026-08-30T14:52:00.000+00:00")
    private Date timeStamp;

    @Schema(description = "Descriptive error message", example = "Resource not found with id: 1")
    private String message;

    @Schema(description = "Request URI or contextual details", example = "uri=/api/posts/1")
    private String details;


    public ErrorDetails(Date timeStamp, String message, String details) {
        this.timeStamp = timeStamp;
        this.message = message;
        this.details = details;
    }

    public Date getTimeStamp() {
        return timeStamp;
    }

    public String getMessage() {
        return message;
    }

    public String getDetails() {
        return details;
    }
}
