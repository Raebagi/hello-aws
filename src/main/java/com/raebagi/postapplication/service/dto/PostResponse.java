package com.raebagi.postapplication.service.dto;

import com.raebagi.postapplication.domain.post.model.Post;

public record PostResponse(
	Long id,
	String title,
	String content
) {

	public static PostResponse of(Post post) {
		return new PostResponse(post.getId(), post.getTitle(), post.getContent());
	}
}
