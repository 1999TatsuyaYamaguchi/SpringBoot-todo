package com.udemy.spring346;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/todo")
public class ToDoController {

	ToDoService service;

	public ToDoController(ToDoService service) {
		this.service = service;
	}

	@PostMapping
	public ToDoModel addTodo(@RequestBody ToDoModel todo) {
		try {
			System.out.println("ToDoを追加しました。");
			return service.add(todo);
		} catch (Exception e) {
			System.out.println("エラー発生：" + e.getMessage());
			return null;
		}
	}

	@GetMapping
	public List<ToDoModel> getList() {
		try {
			return service.allList();
		} catch (Exception e) {
			System.out.println("エラー発生：" + e.getMessage());
			return null;
		}
	}

	@GetMapping("/{id}")
	public ToDoModel getDetail(@PathVariable Long id) {
		try {
			return service.searchId(id);
		} catch (Exception e) {
			System.out.println("エラー発生：" + e.getMessage());
			return null;
		}
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		try {
			service.delete(id);
			System.out.println("ToDoを削除しました。(ID:" + id + ")");
		} catch (Exception e) {
			System.out.println("エラー発生：" + e.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ToDoModel update(@PathVariable Long id, @RequestBody ToDoModel upd) {
		try {
			System.out.println("ToDoを更新しました。");
			return service.updateId(id, upd);
		} catch (Exception e) {
			System.out.println("エラー発生：" + e.getMessage());
			return null;
		}
	}

	@GetMapping("/filter")
	public List<ToDoModel> filtered(@RequestParam(required = false) String status,
			@RequestParam(required = false) String title) {
		try {
			return service.filter(status, title);
		} catch (Exception e) {
			System.out.println("エラー発生：" + e.getMessage());
			return null;
		}
	}

	@GetMapping("/sort")
	public List<ToDoModel> getsortedList() {
		try {
			return service.sortedList();
		} catch (Exception e) {
			System.out.println("エラー発生：" + e.getMessage());
			return null;
		}
	}

}
