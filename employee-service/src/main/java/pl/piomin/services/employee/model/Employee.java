package pl.piomin.services.employee.model;

public record Employee(Long id, Long organizationId, Long departmentId, String name, int age, String position) {

	public Employee(Long organizationId, Long departmentId, String name, int age, String position) {
		this(null, organizationId, departmentId, name, age, position);
	}

	public Employee withId(Long id) {
		return new Employee(id, organizationId, departmentId, name, age, position);
	}

}
