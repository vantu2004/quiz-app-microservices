package com.vantu.quizapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vantu.quizapp.model.Question;
import com.vantu.quizapp.service.QuestionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/question")
public class QuestionController {
	private final QuestionService questionService;

	@GetMapping
	public ResponseEntity<List<Question>> getAllQuestions() {
		List<Question> questions = this.questionService.getAllQuestions();
		if (questions.isEmpty()) {
			return ResponseEntity.noContent().build();
		}

		return ResponseEntity.ok(questions);
	}

	@GetMapping("/{category}")
	public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
		return ResponseEntity.ok(this.questionService.getQuestionsByCategory(category));
	}

	@PostMapping
	public ResponseEntity<Question> addQuestion(@RequestBody Question question) {
		Question saved = questionService.addQuestion(question);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

}
