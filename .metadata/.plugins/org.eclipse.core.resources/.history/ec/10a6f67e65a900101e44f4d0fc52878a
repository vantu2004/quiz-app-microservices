package com.vantu.quizapp.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.vantu.quizapp.model.Question;
import com.vantu.quizapp.model.QuestionDTO;
import com.vantu.quizapp.model.Quiz;
import com.vantu.quizapp.model.Response;
import com.vantu.quizapp.repository.QuestionRepository;
import com.vantu.quizapp.repository.QuizRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuizService {
	private final QuizRepository quizRepository;
	private final QuestionRepository questionRepository;
	private final ModelMapper modelMapper;

	public Quiz createQuiz(String category, int numQ, String title) {
		List<Question> questions = questionRepository.findRandomQuestionsByCategory(category, numQ);

		Quiz quiz = new Quiz();
		quiz.setTitle(title);
		quiz.setQuestions(questions);
		quizRepository.save(quiz);

		return quiz;
	}

	public List<QuestionDTO> findById(Integer id) {
		Quiz quiz = quizRepository.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found"));
		List<QuestionDTO> questionDTOs = quiz.getQuestions().stream().map(q -> modelMapper.map(q, QuestionDTO.class))
				.toList();

		return questionDTOs;
	}

	public int calculateResult(Integer id, List<Response> responses) {
		Quiz quiz = quizRepository.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found"));

		int rightAnswer = 0;

		for (Response r : responses) {
			// tìm câu hỏi tương ứng trong quiz
			Question question = quiz.getQuestions().stream().filter(q -> q.getId().equals(r.getId())).findFirst()
					.orElse(null);

			if (question != null && question.getRightAnswer().equalsIgnoreCase(r.getResponse())) {
				rightAnswer++;
			}
		}

		return rightAnswer;
	}

}
