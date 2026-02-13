package com.udemy.spring346;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class ToDoRepository {

	List<ToDoModel> todoList = new ArrayList<>();
	Long count = 1L;

	public ToDoModel registerTodo(ToDoModel todo) {
		todo.setId(count);
		count++;

		LocalDateTime time = LocalDateTime.now();
		todo.setCreateDay(time);
		todo.setUpdateDay(time);

		todoList.add(todo);
		return todo;
	}

	public List<ToDoModel> allTodo() {
		return todoList;
	}

	public ToDoModel searchTodo(Long id) {
		for (ToDoModel todo : todoList) {
			if (todo.getId().equals(id)) {
				return todo;
			}
		}
		return null;
	}

	public void deleteTodo(Long id) {
		for (int i = 0; i < todoList.size(); i++) {
			ToDoModel todo = todoList.get(i);
			if (todo.getId().equals(id)) {
				todoList.remove(i);
				break;
			}
		}
	}

	public ToDoModel updateTodo(Long id, ToDoModel upd) {
		ToDoModel tdm = searchTodo(id);
		tdm.setTitle(upd.getTitle());
		tdm.setStatus(upd.getStatus());
		tdm.setDetail(upd.getDetail());
		tdm.setUpdateDay(LocalDateTime.now());
		return tdm;
	}

	public List<ToDoModel> filterTodo(String status, String title) {
		List<ToDoModel> filteredResult = new ArrayList<>();
		for (ToDoModel todo : todoList) {
			if (todo.getStatus().equals(status) && todo.getTitle().equals(title)) {
				filteredResult.add(todo);
			}
		}
		return filteredResult;
	}

	public List<ToDoModel> copyList() {
		return new ArrayList<>(todoList);
	}

	public List<ToDoModel> sortIdAndStatus() {

		List<ToDoModel> idList = copyList();

		for (int i = 0; i < idList.size() - 1; i++) {
			for (int j = i + 1; j < idList.size(); j++) {
				if (idList.get(i).getId().longValue() > idList.get(j).getId().longValue()) {
					ToDoModel cop = idList.get(i);
					idList.set(i, idList.get(j));
					idList.set(j, cop);
				}
			}
		}

		List<ToDoModel> todoStatusList = new ArrayList<>();
		List<ToDoModel> doingStatusList = new ArrayList<>();
		List<ToDoModel> doneStatusList = new ArrayList<>();

		for (ToDoModel todo : idList) {
			if (todo.getStatus().equals("TODO")) {
				todoStatusList.add(todo);
			} else if (todo.getStatus().equals("DOING")) {
				doingStatusList.add(todo);
			} else if (todo.getStatus().equals("DONE")) {
				doneStatusList.add(todo);
			}
		}

		List<ToDoModel> finalList = new ArrayList<>();
		finalList.addAll(todoStatusList);
		finalList.addAll(doingStatusList);
		finalList.addAll(doneStatusList);

		return finalList;
	}

}
