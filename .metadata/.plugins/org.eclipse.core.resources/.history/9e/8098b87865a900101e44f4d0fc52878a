package com.vantu.quizapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vantu.quizapp.model.Response;
import com.vantu.quizapp.service.QuizService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/quiz")
public class QuizController {

	private final QuizService quizService;

	@PostMapping
	public ResponseEntity<?> createQuiz(@RequestParam String category, @RequestParam int numQ,
			@RequestParam String title) {
		return ResponseEntity.status(HttpStatus.CREATED).body(quizService.createQuiz(category, numQ, title));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getQuiz(@PathVariable Integer id) {
		return ResponseEntity.ok(quizService.findById(id));
	}

	@PostMapping("/submit/{id}")
	public ResponseEntity<?> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses) {
		return ResponseEntity.ok(quizService.calculateResult(id, responses));
	}
}
