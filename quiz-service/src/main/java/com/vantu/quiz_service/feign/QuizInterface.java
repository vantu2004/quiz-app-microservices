package com.vantu.quiz_service.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.vantu.quiz_service.model.QuestionDTO;
import com.vantu.quiz_service.model.Response;

@FeignClient("question-service")
public interface QuizInterface {
	// lấy câu hỏi ngẫu nhiên có category và số lượng tương ứng cho quiz
	@GetMapping("/api/question-service/quiz")
	public ResponseEntity<List<Integer>> getQuestionIdsForQuiz(@RequestParam String categoryName,
			@RequestParam int numQuestions);

	// lấy danh sách câu hỏi dựa vào list ids truyền vào
	@PostMapping("/api/question-service/questions")
	public ResponseEntity<List<QuestionDTO>> getQuestionsByIds(@RequestBody List<Integer> questionIds);

	// tính điểm
	@PostMapping("/api/question-service/score")
	public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses);
}
