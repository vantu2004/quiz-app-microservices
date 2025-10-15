package com.vantu.question_service.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.vantu.question_service.model.Question;
import com.vantu.question_service.model.QuestionDTO;
import com.vantu.question_service.model.Response;
import com.vantu.question_service.repository.QuestionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuestionService {
	private final QuestionRepository questionRepository;
	private final ModelMapper modelMapper;

	public List<Question> getAllQuestions() {
		return this.questionRepository.findAll();
	}

	public List<Question> getQuestionsByCategory(String category) {
		return questionRepository.findByCategory(category);
	}

	public Question addQuestion(Question question) {
		return questionRepository.save(question);
	}

	public List<Integer> getQuestionIdsForQuiz(String categoryName, int numQuestions) {
		if (!questionRepository.existsByCategory(categoryName)) {
			throw new RuntimeException("Category not found");
		}

		return questionRepository.findRandomQuestionsByCategory(categoryName, numQuestions);
	}

	public List<QuestionDTO> getQuestionsByIds(List<Integer> questionIds) {
		List<QuestionDTO> questionDTOs = new ArrayList<QuestionDTO>();
		for (Integer id : questionIds) {
			Question question = questionRepository.findById(id)
					.orElseThrow(() -> new RuntimeException("Question not found"));
			questionDTOs.add(modelMapper.map(question, QuestionDTO.class));
		}

		return questionDTOs;
	}

	public Integer getScore(List<Response> responses) {
		int rightAnswer = 0;
		for (Response r : responses) {
			Question question = questionRepository.findById(r.getId())
					.orElseThrow(() -> new RuntimeException("Question not found"));
			if (question.getRightAnswer().equalsIgnoreCase(r.getResponse())) {
				rightAnswer++;
			}
		}

		return rightAnswer;
	}

}
