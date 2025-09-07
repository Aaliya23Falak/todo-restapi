package in.pumo.todo.restapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.pumo.todo.restapi.dto.TodoDto;
import in.pumo.todo.restapi.service.TodoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/todos")
public class TodoController {
	private TodoService todoService;

	// adds a new Todo
	// POST REQUEST
	// https://localhost:9090/api/todos
	@PostMapping
	public ResponseEntity<TodoDto> addTodo(@RequestBody @Valid TodoDto todoDto) {
		TodoDto savedTodoDto = todoService.addTodo(todoDto);

		return new ResponseEntity<>(savedTodoDto, HttpStatus.CREATED);

	}

	// Get all new Todo
	// GET REQUEST
	// https://localhost:9090/api/todos
	@GetMapping
	public ResponseEntity<List<TodoDto>> getAllTodos() {
		List<TodoDto> todoDtoList = todoService.getAllTodos();
		return new ResponseEntity<>(todoDtoList, HttpStatus.OK);
	}

	
	// Get Todo by id
		// GET REQUEST
		// https://localhost:9090/api/todos/{id}
		@GetMapping("/{id}")
		public ResponseEntity<TodoDto> getTodoById(@PathVariable("id") Long todoId) {
			TodoDto todoDto = todoService.getTodoById(todoId);
			return new ResponseEntity<>(todoDto, HttpStatus.OK);
		}

}
