package com.vantu.quiz_service.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.vantu.quiz_service.feign.QuizInterface;
import com.vantu.quiz_service.model.QuestionDTO;
import com.vantu.quiz_service.model.Quiz;
import com.vantu.quiz_service.model.QuizDTO;
import com.vantu.quiz_service.model.Response;
import com.vantu.quiz_service.repository.QuizRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuizService {
	private final QuizRepository quizRepository;
	private final QuizInterface quizInterface;

	public Quiz createQuiz(QuizDTO quizDTO) {
		try {
			ResponseEntity<List<Integer>> response = quizInterface.getQuestionIdsForQuiz(quizDTO.getCategory(),
					quizDTO.getNumQ());
			List<Integer> questionIds = response.getBody();

			Quiz quiz = new Quiz();
			quiz.setTitle(quizDTO.getTitle());
			quiz.setQuestionIds(questionIds);

			return quizRepository.save(quiz);
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage());
		}
	}

	public List<QuestionDTO> findById(Integer id) {
		Quiz quiz = quizRepository.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found"));
		List<Integer> questionIds = quiz.getQuestionIds();

		List<QuestionDTO> questionDTOs = quizInterface.getQuestionsByIds(questionIds).getBody();

		return questionDTOs;
	}

	public int calculateResult(List<Response> responses) {
		return quizInterface.getScore(responses).getBody();
	}

}
