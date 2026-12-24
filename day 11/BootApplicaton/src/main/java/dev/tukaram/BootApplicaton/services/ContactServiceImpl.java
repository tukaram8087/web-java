package dev.tukaram.BootApplicaton.services;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dev.tukaram.BootApplicaton.dao.ContactDAO;
import dev.tukaram.BootApplicaton.dto.ContactDTO;
import dev.tukaram.BootApplicaton.entity.Contact;

@Service
public class ContactServiceImpl implements ContactService {

	
	@Autowired
	private ContactDAO contactDAO;
	
	@Override
	public void createContact(ContactDTO dto) {
		Contact objContact = new Contact();
		BeanUtils.copyProperties(dto, objContact);
		contactDAO.createContact(objContact);

	}

	@Override
    public Iterator<ContactDTO> getAllContacts() {
        ArrayList<ContactDTO> list = new ArrayList<>();
        Iterator<Contact> iter = contactDAO.allContacts();
        while (iter.hasNext()) {
            Contact objContact = iter.next();
            ContactDTO dto = new ContactDTO();
            BeanUtils.copyProperties(objContact, dto);
            list.add(dto);
        }
        return list.iterator();
    }

	@Override
    public ContactDTO getContactById(int id) {
        Contact contact = contactDAO.findContactById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found with id: " + id));
        ContactDTO dto = new ContactDTO();
        BeanUtils.copyProperties(contact, dto);
        return dto;
    }
}
