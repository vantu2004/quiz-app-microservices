package com.vantu.quiz_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vantu.quiz_service.model.QuizDTO;
import com.vantu.quiz_service.model.Response;
import com.vantu.quiz_service.service.QuizService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/quiz-service")
public class QuizController {

	private final QuizService quizService;

	@PostMapping
	public ResponseEntity<?> createQuiz(@RequestBody QuizDTO quizDTO) {
		return ResponseEntity.status(HttpStatus.CREATED).body(quizService.createQuiz(quizDTO));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getQuiz(@PathVariable Integer id) {
		return ResponseEntity.ok(quizService.findById(id));
	}

	@PostMapping("/submit")
	public ResponseEntity<?> submitQuiz(@RequestBody List<Response> responses) {
		return ResponseEntity.ok(quizService.calculateResult(responses));
	}
}
