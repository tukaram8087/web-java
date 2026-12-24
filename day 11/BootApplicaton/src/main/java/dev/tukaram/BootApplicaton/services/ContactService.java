package dev.tukaram.BootApplicaton.services;

import java.util.Iterator;
import java.util.Optional;

import dev.tukaram.BootApplicaton.dto.ContactDTO;
import dev.tukaram.BootApplicaton.entity.Contact;

public interface ContactService {
	
	void createContact(ContactDTO dto);
	Iterator<ContactDTO> getAllContacts();
	ContactDTO getContactById(int id);
}
