package dev.tukaram.BootApplicaton.dao;

import java.util.Iterator;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import dev.tukaram.BootApplicaton.dto.ContactDTO;
import dev.tukaram.BootApplicaton.entity.Contact;
import dev.tukaram.BootApplicaton.repository.ContactRepository;
@Repository
public class ContactDAOImpl implements ContactDAO {

	@Autowired
	private ContactRepository contactRepository;
	
	@Override
	public void createContact(Contact contact) {
		 contactRepository.save(contact);

	}

	@Override
	public Iterator<Contact> allContacts() {
		return contactRepository.findAll().iterator();
	}

	@Override
    public Optional<Contact> findContactById(int id) {
        return contactRepository.findById(id);
    }

}
