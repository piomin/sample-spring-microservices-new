package pl.piomin.services.employee.repository;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

import pl.piomin.services.employee.exception.EmployeeNotFoundException;
import pl.piomin.services.employee.model.Employee;

public class EmployeeRepository {

	private final List<Employee> employees = new CopyOnWriteArrayList<>();
	private final AtomicLong sequence = new AtomicLong();

	public Employee add(Employee employee) {
		Employee saved = employee.withId(sequence.incrementAndGet());
		employees.add(saved);
		return saved;
	}

	public Employee findById(Long id) {
		return employees.stream()
				.filter(a -> a.id().equals(id))
				.findFirst()
				.orElseThrow(() -> new EmployeeNotFoundException(id));
	}

	public List<Employee> findAll() {
		return employees;
	}

	public List<Employee> findByDepartment(Long departmentId) {
		return employees.stream()
				.filter(a -> Objects.equals(a.departmentId(), departmentId))
				.toList();
	}

	public List<Employee> findByOrganization(Long organizationId) {
		return employees.stream()
				.filter(a -> Objects.equals(a.organizationId(), organizationId))
				.toList();
	}

}
