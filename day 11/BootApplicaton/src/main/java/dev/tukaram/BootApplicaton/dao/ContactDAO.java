package dev.tukaram.BootApplicaton.dao;

import java.util.Iterator;
import java.util.Optional;

import dev.tukaram.BootApplicaton.dto.ContactDTO;
import dev.tukaram.BootApplicaton.entity.Contact;

public interface ContactDAO {
	void createContact(Contact contact);
	Iterator<Contact> allContacts();
	Optional<Contact> findContactById(int id);
	
 
}
