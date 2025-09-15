package com.example.todo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.todo.dao.TodosDao;
import com.example.todo.model.Todo;

@Controller
public class TodoController {
	
	@Autowired
	TodosDao todosDao;
	
	@GetMapping("/")
	public String listTodo(Model model) {
		List<Todo> list= todosDao.selectAll();
		model.addAttribute("list",list);
		return "list";
	}
}
