package com.raebagi.postapplication.service;

import org.springframework.stereotype.Service;

import com.raebagi.postapplication.domain.post.model.Post;
import com.raebagi.postapplication.service.dto.PostResponse;
import com.raebagi.postapplication.service.dto.RegisterPostRequest;
import com.raebagi.postapplication.domain.post.repository.PostRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostService {

	private final PostRepo postRepo;

	public void create(RegisterPostRequest request) {
		Post post = request.toEntity(request);
		Post savedPost = postRepo.save(post);
	}

	public PostResponse getPost(Long id) {
		return PostResponse.of(postRepo.findById(id).get());
	}
}
