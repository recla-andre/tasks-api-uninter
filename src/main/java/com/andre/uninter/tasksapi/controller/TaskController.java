package com.andre.uninter.tasksapi.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.andre.uninter.tasksapi.model.Task;
import com.andre.uninter.tasksapi.repository.TasksRepository;

@RestController
@RequestMapping({ "/tarefas" })
public class TaskController {

	private TasksRepository _repository;

	public TaskController(TasksRepository repository) {
		this._repository = repository;
	}

	@GetMapping
	public List<Task> findAll() {
		return _repository.findAll();
	}

	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable long id) {
		return _repository.findById(id).map(record -> ResponseEntity.ok().body(record))
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public Task create(@RequestBody Task task) {
		return _repository.save(task);
	}

	@PutMapping(value = "/{id}")
	public ResponseEntity<?> update(@PathVariable("id") long id, @RequestBody Task task) {
		return _repository.findById(id).map(record -> {
			record.setDataEntrega(task.getDataEntrega());
			record.setNome(task.getNome());
			record.setResponsavel(task.getResponsavel());
			Task updated = _repository.save(record);
			return ResponseEntity.ok().body(updated);
		}).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping(path = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable long id) {
		return _repository.findById(id).map(record -> {
			_repository.deleteById(id);
			return ResponseEntity.ok().build();
		}).orElse(ResponseEntity.notFound().build());
	}

}
