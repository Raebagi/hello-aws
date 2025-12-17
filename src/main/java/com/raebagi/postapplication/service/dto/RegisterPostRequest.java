package com.raebagi.postapplication.service.dto;

import com.raebagi.postapplication.domain.post.model.Post;

public record RegisterPostRequest(
	Long id,
	String title,
	String content
) {
	public Post toEntity(RegisterPostRequest registerPostRequest) {
		return new Post(id ,title, content);}
}
