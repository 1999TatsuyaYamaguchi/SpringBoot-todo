package com.udemy.spring346;

import java.time.LocalDateTime;

public class ToDoModel {

	Long id;
	String title;
	String status;
	String detail;

	LocalDateTime createDay;
	LocalDateTime updateDay;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDetail() {
		return detail;
	}

	public void setDetail(String detail) {
		this.detail = detail;
	}

	public LocalDateTime getCreateDay() {
		return createDay;
	}

	public void setCreateDay(LocalDateTime createDay) {
		this.createDay = createDay;
	}

	public LocalDateTime getUpdateDay() {
		return updateDay;
	}

	public void setUpdateDay(LocalDateTime updateDay) {
		this.updateDay = updateDay;
	}

}