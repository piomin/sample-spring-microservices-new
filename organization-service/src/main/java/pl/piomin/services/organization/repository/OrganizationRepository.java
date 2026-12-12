package pl.piomin.services.organization.repository;

import pl.piomin.services.organization.exception.OrganizationNotFoundException;
import pl.piomin.services.organization.model.Organization;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

public class OrganizationRepository {

	private final List<Organization> organizations = new CopyOnWriteArrayList<>();
	private final AtomicLong sequence = new AtomicLong();

	public Organization add(Organization organization) {
		Organization saved = organization.withId(sequence.incrementAndGet());
		organizations.add(saved);
		return saved;
	}

	public Organization findById(Long id) {
		return organizations.stream()
				.filter(a -> a.id().equals(id))
				.findFirst()
				.orElseThrow(() -> new OrganizationNotFoundException(id));
	}

	public List<Organization> findAll() {
		return organizations;
	}

}
