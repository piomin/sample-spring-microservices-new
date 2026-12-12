package pl.piomin.services.department.exception;

public class DepartmentNotFoundException extends RuntimeException {

	public DepartmentNotFoundException(Long id) {
		super("Department with id %d not found".formatted(id));
	}

}
