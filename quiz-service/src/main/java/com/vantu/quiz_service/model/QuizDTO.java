package com.vantu.quiz_service.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuizDTO {
	String category;
	Integer numQ;
	String title;
}
