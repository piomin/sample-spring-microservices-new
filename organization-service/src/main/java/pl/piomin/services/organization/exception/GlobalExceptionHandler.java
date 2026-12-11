package pl.piomin.services.organization.exception;

import java.net.URI;
import java.util.NoSuchElementException;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler({OrganizationNotFoundException.class, NoSuchElementException.class})
	public ProblemDetail handleNotFound(Exception e, HttpServletRequest request) {
		ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
		problem.setTitle("Organization not found");
		problem.setInstance(URI.create(request.getRequestURI()));
		return problem;
	}

}
