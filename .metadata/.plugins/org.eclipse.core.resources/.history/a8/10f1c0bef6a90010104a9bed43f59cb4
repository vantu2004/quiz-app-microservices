package com.vantu.question_service.controller;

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

import com.vantu.question_service.model.Question;
import com.vantu.question_service.model.QuestionDTO;
import com.vantu.question_service.model.Response;
import com.vantu.question_service.service.QuestionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/question-service")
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

	// lấy câu hỏi ngẫu nhiên có category và số lượng tương ứng cho quiz
	@GetMapping("/quiz")
	public ResponseEntity<?> getQuestionIdsForQuiz(@RequestParam String categoryName, @RequestParam int numQuestions) {
		List<Integer> questionIdsForQuiz = questionService.getQuestionIdsForQuiz(categoryName, numQuestions);
		if (questionIdsForQuiz.isEmpty()) {
			return ResponseEntity.noContent().build();
		}

		return ResponseEntity.ok(questionIdsForQuiz);
	}

	// lấy danh sách câu hỏi dựa vào list ids truyền vào
	@PostMapping("/questions")
	public ResponseEntity<?> getQuestionsByIds(@RequestBody List<Integer> questionIds) {
		List<QuestionDTO> questionDTOs = questionService.getQuestionsByIds(questionIds);
		if (questionDTOs.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(questionDTOs);
	}

	// tính điểm
	@PostMapping("/score")
	public ResponseEntity<?> getScore(@RequestBody List<Response> responses) {
		return ResponseEntity.ok(questionService.getScore(responses));
	}
}
