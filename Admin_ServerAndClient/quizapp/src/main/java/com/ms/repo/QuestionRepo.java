package com.ms.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ms.entity.Question;

public interface QuestionRepo extends JpaRepository<Question,Integer>{
	public List<Question> findBycategory(String category);
}
