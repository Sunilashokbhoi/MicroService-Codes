package com.ms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ms.entity.Question;
import com.ms.repo.QuestionRepo;

@Service
public class QuestionService {
	@Autowired
	QuestionRepo repo;
	
	public List<Question> getAllQuestions() {
		return repo.findAll();
	}

	public List<Question> getQuestionsByCatgory(String category) {
		return repo.findBycategory(category);
	}

	public String addQuestion(Question question) {
		repo.save(question);
		return "Question Added Successfully ...";
	}
	public String deletQuestionByid(int id) {
		Optional<Question> question = repo.findById(id);
		if(question.isEmpty()) {
			return "Question not Found ";
		}
		else {
			return "Question Deleted";
		}
	}
}
