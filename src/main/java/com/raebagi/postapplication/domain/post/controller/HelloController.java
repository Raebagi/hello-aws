package com.raebagi.postapplication.domain.post.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.raebagi.postapplication.domain.post.model.Post;
import com.raebagi.postapplication.service.dto.PostResponse;
import com.raebagi.postapplication.service.dto.RegisterPostRequest;
import com.raebagi.postapplication.service.PostService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/posts")
public class HelloController {

	private final PostService postService;

	@PostMapping
	public ResponseEntity<?> save(@RequestBody RegisterPostRequest registerPostRequest) {
		postService.create(registerPostRequest);
		return ResponseEntity.ok().build();
	}

	@GetMapping("/hello")
	public ResponseEntity<String> hello() {
		return ResponseEntity.ok("Hello World");
	}

	@GetMapping("/{id}")
	public PostResponse getPost(@PathVariable Long id) {
		return postService.getPost(id);
	}
}
