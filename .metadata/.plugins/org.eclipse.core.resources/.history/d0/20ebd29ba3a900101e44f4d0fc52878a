package com.vantu.quizapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vantu.quizapp.model.Question;
import com.vantu.quizapp.repository.QuestionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuestionService {
	private final QuestionRepository questionRepository;

	public List<Question> getAllQuestions() {
		return this.questionRepository.findAll();
	}

	public List<Question> getQuestionsByCategory(String category) {
		return questionRepository.findByCategory(category);
	}

	public Question addQuestion(Question question) {
		return questionRepository.save(question);
	}

}
