package pl.piomin.services.organization.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import pl.piomin.services.organization.client.DepartmentClient;
import pl.piomin.services.organization.client.EmployeeClient;
import pl.piomin.services.organization.model.Organization;
import pl.piomin.services.organization.repository.OrganizationRepository;

import static net.logstash.logback.argument.StructuredArguments.kv;

@RestController
public class OrganizationController {

	private static final Logger LOGGER = LoggerFactory.getLogger(OrganizationController.class);
	
	OrganizationRepository repository;
	DepartmentClient departmentClient;
	EmployeeClient employeeClient;

	public OrganizationController(OrganizationRepository repository, DepartmentClient departmentClient, EmployeeClient employeeClient) {
		this.repository = repository;
		this.departmentClient = departmentClient;
		this.employeeClient = employeeClient;
	}

	@PostMapping("/")
	public Organization add(@RequestBody Organization organization) {
		LOGGER.info("Organization add {}", kv("name", organization.name()));
		return repository.add(organization);
	}
	
	@GetMapping("/")
	public List<Organization> findAll() {
		LOGGER.info("Organization find all");
		return repository.findAll();
	}
	
	@GetMapping("/{id}")
	public Organization findById(@PathVariable("id") Long id) {
		LOGGER.info("Organization find {}", kv("organizationId", id));
		return repository.findById(id);
	}

	@GetMapping("/{id}/with-departments")
	public Organization findByIdWithDepartments(@PathVariable("id") Long id) {
		LOGGER.info("Organization with departments find {}", kv("organizationId", id));
		Organization organization = repository.findById(id);
		return organization.withDepartments(departmentClient.findByOrganization(organization.id()));
	}
	
	@GetMapping("/{id}/with-departments-and-employees")
	public Organization findByIdWithDepartmentsAndEmployees(@PathVariable("id") Long id) {
		LOGGER.info("Organization with departments and employees find {}", kv("organizationId", id));
		Organization organization = repository.findById(id);
		return organization.withDepartments(departmentClient.findByOrganizationWithEmployees(organization.id()));
	}
	
	@GetMapping("/{id}/with-employees")
	public Organization findByIdWithEmployees(@PathVariable("id") Long id) {
		LOGGER.info("Organization with employees find {}", kv("organizationId", id));
		Organization organization = repository.findById(id);
		return organization.withEmployees(employeeClient.findByOrganization(organization.id()));
	}
	
}
