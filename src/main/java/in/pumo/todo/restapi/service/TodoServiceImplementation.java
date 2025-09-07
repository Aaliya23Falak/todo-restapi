package in.pumo.todo.restapi.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import in.pumo.todo.restapi.dto.TodoDto;
import in.pumo.todo.restapi.entity.Todo;
import in.pumo.todo.restapi.exception.TodoNotFoundException;
import in.pumo.todo.restapi.repository.TodoRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TodoServiceImplementation implements TodoService {

	private TodoRepository todoRepository;
	private ModelMapper modelMapper;

	@Override
	public TodoDto addTodo(TodoDto todox) {

		// converting TodoDto=> Todo JPA Entity
//		Todo y = new Todo();
//		y.setUsername(todox.getUsername());
//		y.setDescription(todox.getDescription());
//		y.setTargetDate(todox.getTargetDate());
//		y.setCompleted(todox.getCompleted());

		Todo todo = modelMapper.map(todox, Todo.class);
		// saving Todo in database
		Todo savedTodo = todoRepository.save(todo);

		// converting Todo JPA Entity=> TodoDto
//		TodoDto savedTodoDto = new TodoDto();
//		savedTodoDto.setId(savedTodo.getId());
//		savedTodoDto.setUsername(savedTodo.getUsername());
//		savedTodoDto.setDescription(savedTodo.getDescription());
//		savedTodoDto.setTargetDate(savedTodo.getTargetDate());
//		savedTodoDto.setCompleted(savedTodo.getCompleted());

		TodoDto savedTodoDto = modelMapper.map(savedTodo, TodoDto.class);
		return savedTodoDto;
	}

	@Override
	public List<TodoDto> getAllTodos() {
		List<Todo> todoList = todoRepository.findAll();
		List<TodoDto> todoDtoList = todoList.stream()
				.map(todo -> modelMapper
				.map(todo, TodoDto.class))
				.toList();

		return todoDtoList;
	}

	@Override
	public TodoDto getTodoById(Long id) {
		Todo todo=todoRepository.findById(id)
				.orElseThrow(() ->new TodoNotFoundException("Todo not found with id:"+id));
		TodoDto todoDto=modelMapper.map(todo, TodoDto.class);
		return todoDto;
	}

}
