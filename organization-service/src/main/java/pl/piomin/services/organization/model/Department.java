package pl.piomin.services.organization.model;

import java.util.List;

public record Department(Long id, String name, List<Employee> employees) {

	public Department {
		employees = employees == null ? List.of() : List.copyOf(employees);
	}

}
