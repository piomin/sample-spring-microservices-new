package pl.piomin.services.organization.model;

import java.util.List;

public record Organization(Long id, String name, String address, List<Department> departments, List<Employee> employees) {

	public Organization {
		departments = departments == null ? List.of() : List.copyOf(departments);
		employees = employees == null ? List.of() : List.copyOf(employees);
	}

	public Organization(String name, String address) {
		this(null, name, address, List.of(), List.of());
	}

	public Organization withId(Long id) {
		return new Organization(id, name, address, departments, employees);
	}

	public Organization withDepartments(List<Department> departments) {
		return new Organization(id, name, address, departments, employees);
	}

	public Organization withEmployees(List<Employee> employees) {
		return new Organization(id, name, address, departments, employees);
	}

}
