package dev.pratham.lms.aop;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import dev.pratham.lms.exceptions.BookException;
import dev.pratham.lms.services.MailService;

@ControllerAdvice
public class BookAspect extends ResponseEntityExceptionHandler {

	
	@Autowired
    private MailService mailService;

    @ExceptionHandler(BookException.class)
    public ResponseEntity<Object> handleBookException(BookException except, WebRequest wr) {
        System.out.println("Trying to send email");
        mailService.sendmail(
                "frankelsinfotech@gmail.com",
                "Exception at " + wr.getContextPath(),
                except.toString()
        );
        System.out.println("Finished sending mail");

        return handleExceptionInternal(
                except,
                "There was an issue " + except.getMessage(),
                new HttpHeaders(),
                HttpStatus.OK,
                wr
        );
    }
    
}
