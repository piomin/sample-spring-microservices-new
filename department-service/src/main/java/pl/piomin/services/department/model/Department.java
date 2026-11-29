package pl.piomin.services.department.model;

import java.util.List;

public record Department(Long id, Long organizationId, String name, List<Employee> employees) {

	public Department {
		employees = employees == null ? List.of() : List.copyOf(employees);
	}

	public Department(Long organizationId, String name) {
		this(null, organizationId, name, List.of());
	}

	public Department withId(Long id) {
		return new Department(id, organizationId, name, employees);
	}

	public Department withEmployees(List<Employee> employees) {
		return new Department(id, organizationId, name, employees);
	}

}
