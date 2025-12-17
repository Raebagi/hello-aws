package com.raebagi.postapplication.domain.post.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.raebagi.postapplication.domain.post.model.Post;

@Repository
public interface PostRepo extends JpaRepository<Post,Long> {

}
