package com.andre.uninter.tasksapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.andre.uninter.tasksapi.model.Task;

public interface TasksRepository extends JpaRepository<Task, Long> {

}
