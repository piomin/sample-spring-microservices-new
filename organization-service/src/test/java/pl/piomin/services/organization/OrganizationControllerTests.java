package pl.piomin.services.organization;

import org.instancio.Instancio;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;
import pl.piomin.services.organization.client.DepartmentClient;
import pl.piomin.services.organization.model.Department;
import pl.piomin.services.organization.model.Organization;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    properties = {
        "spring.cloud.discovery.enabled=false",
        "spring.cloud.config.discovery.enabled=false"
    }
)
@AutoConfigureRestTestClient
public class OrganizationControllerTests {

    @Autowired
    RestTestClient restClient;
    @MockitoBean
    DepartmentClient departmentClient;

    @Test
    void findAll() {
        restClient.get()
                .exchange()
                .expectStatus().is2xxSuccessful()
                .expectBody(Organization[].class)
                .value(organizations -> assertTrue(organizations.length > 0));
    }

    @Test
    void findById() {
        restClient.get().uri("/{id}", 1L)
                .exchange()
                .expectStatus().is2xxSuccessful()
                .expectBody(Organization.class)
                .value(organization -> assertNotNull(organization.id()))
                .value(organization -> assertNotNull(organization.name()))
                .value(organization -> assertEquals(1L, organization.id()));
    }

    @Test
    void findByIdWithDepartments() {
        Mockito.when(departmentClient.findByOrganization(Mockito.anyLong()))
                .thenReturn(Instancio.ofList(Department.class).create());
        restClient.get().uri("/{id}/with-departments", 1L)
                .exchange()
                .expectStatus().is2xxSuccessful()
                .expectBody(Organization.class)
                .value(organization -> assertNotNull(organization.id()))
                .value(organization -> assertFalse(organization.departments().isEmpty()));
    }

    @Test
    void add() {
        Organization department = Instancio.create(Organization.class);
        restClient.post().body(department)
                .exchange()
                .expectStatus().is2xxSuccessful()
                .expectBody(Organization.class)
                .value(org -> assertNotNull(org.id()))
                .value(org -> assertNotNull(org.name()));
    }

    @Test
    void findByIdNotFound() {
        restClient.get().uri("/{id}", 999999L)
                .exchange()
                .expectStatus().isNotFound()
                .expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON)
                .expectBody()
                .jsonPath("$.status").isEqualTo(404)
                .jsonPath("$.title").isEqualTo("Organization not found")
                .jsonPath("$.detail").isEqualTo("Organization with id 999999 not found")
                .jsonPath("$.instance").isEqualTo("/999999");
    }

    @Test
    void findByIdWithDepartmentsNotFound() {
        restClient.get().uri("/{id}/with-departments", 999999L)
                .exchange()
                .expectStatus().isNotFound()
                .expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON)
                .expectBody()
                .jsonPath("$.title").isEqualTo("Organization not found")
                .jsonPath("$.instance").isEqualTo("/999999/with-departments");
        Mockito.verifyNoInteractions(departmentClient);
    }
}
