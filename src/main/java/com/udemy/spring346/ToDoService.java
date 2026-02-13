package com.udemy.spring346;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ToDoService {

	ToDoRepository repository;

	public ToDoService(ToDoRepository repository) {
		this.repository = repository;
	}

	public ToDoModel add(ToDoModel todo) {
		return repository.registerTodo(todo);
	}

	public List<ToDoModel> allList() {
		return repository.allTodo();
	}

	public ToDoModel searchId(Long id) {
		return repository.searchTodo(id);
	}

	public void delete(Long id) {
		repository.deleteTodo(id);
	}

	public ToDoModel updateId(Long id, ToDoModel upd) {
		return repository.updateTodo(id, upd);
	}

	public List<ToDoModel> filter(String status, String title) {
		return repository.filterTodo(status, title);
	}

	public List<ToDoModel> sortedList() {
		return repository.sortIdAndStatus();
	}

}
