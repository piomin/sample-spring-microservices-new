package pl.piomin.services.organization;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.util.Assert;
import pl.piomin.services.organization.exception.OrganizationNotFoundException;
import pl.piomin.services.organization.model.Organization;
import pl.piomin.services.organization.repository.OrganizationRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrganizationRepositoryTest {

    private static OrganizationRepository repository = new OrganizationRepository();

    @Test
    @Order(1)
    public void testAddOrganization() {
        Organization organization = new Organization("Test", "Test Street");
        organization = repository.add(organization);
        Assert.notNull(organization, "Organization is null.");
        Assert.isTrue(organization.id() == 1L, "Organization bad id.");
    }

    @Test
    @Order(2)
    public void testFindAll() {
        List<Organization> organizations = repository.findAll();
        Assert.isTrue(organizations.size() == 1, "Organizations size is wrong.");
        Assert.isTrue(organizations.get(0).id() == 1L, "Organization bad id.");
    }

    @Test
    @Order(3)
    public void testFindById() {
        Organization organization = repository.findById(1L);
        Assert.notNull(organization, "Organization not found.");
        Assert.isTrue(organization.id() == 1L, "Organization bad id.");
    }

    @Test
    void testFindByIdNotFound() {
        OrganizationNotFoundException e = assertThrows(OrganizationNotFoundException.class, () -> new OrganizationRepository().findById(999999L));
        assertEquals("Organization with id 999999 not found", e.getMessage());
    }

}
