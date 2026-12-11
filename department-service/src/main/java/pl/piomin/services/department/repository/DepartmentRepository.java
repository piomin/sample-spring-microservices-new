package pl.piomin.services.department.repository;

import pl.piomin.services.department.exception.DepartmentNotFoundException;
import pl.piomin.services.department.model.Department;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

public class DepartmentRepository {

	private final List<Department> departments = new CopyOnWriteArrayList<>();
	private final AtomicLong sequence = new AtomicLong();

	public Department add(Department department) {
		Department saved = department.withId(sequence.incrementAndGet());
		departments.add(saved);
		return saved;
	}

	public Department findById(Long id) {
		return departments.stream()
				.filter(a -> a.id().equals(id))
				.findFirst()
				.orElseThrow(() -> new DepartmentNotFoundException(id));
	}

	public List<Department> findAll() {
		return departments;
	}

	public List<Department> findByOrganization(Long organizationId) {
		return departments.stream()
				.filter(a -> Objects.equals(a.organizationId(), organizationId))
				.toList();
	}

}
