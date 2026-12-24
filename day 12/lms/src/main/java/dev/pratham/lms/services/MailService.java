package dev.pratham.lms.services;

public interface MailService {
	
	boolean sendmail(String to, String subject, String message);
}
