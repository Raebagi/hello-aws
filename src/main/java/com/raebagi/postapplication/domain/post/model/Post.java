package com.raebagi.postapplication.domain.post.model;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EntityListeners(AuditingEntityListener.class)
public class Post {

	@Column
	@Id
	private Long id;

	@Column
	private String title;

	@Column
	private String content;

	@Builder(access = AccessLevel.PRIVATE)
	public Post(Long id, String title, String content) {
		this.id = id;
		this.title = title;
		this.content = content;
	}
}
