package com.ms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ms.entity.Question;
import com.ms.service.QuestionService;

@RestController
@RequestMapping("/questions")//8090
public class QuestionController {
	@Autowired
	QuestionService service;
	
	@GetMapping("/getallquestions")
	public List<Question> getAllQuestions() {
		return service.getAllQuestions();
	}
	
	@GetMapping("/category/{category}")
	public List<Question> getQuestionsByCategory(@PathVariable String category){
		return service.getQuestionsByCatgory(category);
	}
	@PostMapping("/add")
	public String addQuestion(@RequestBody Question question) {
		return service.addQuestion(question);
	}
		@DeleteMapping("/deletebyid/{id}")
	public String deleteQuestionByid(@PathVariable int id) {
		return service.deletQuestionByid(id);
	
	}
}
