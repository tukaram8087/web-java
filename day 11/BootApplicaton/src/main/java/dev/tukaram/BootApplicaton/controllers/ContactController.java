package dev.tukaram.BootApplicaton.controllers;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import dev.tukaram.BootApplicaton.dto.ContactDTO;
import dev.tukaram.BootApplicaton.services.ContactService;

@RestController
public class ContactController {
	@Autowired
    private ContactService contactService;

    @GetMapping("/allContacts")
    public Iterator<ContactDTO> allContacts() {
    	System.out.println("running contact");
        return contactService.getAllContacts();
    }

    @PostMapping("/newContact")
    public void createNewContact(@RequestBody ContactDTO dto) {
        contactService.createContact(dto);
    }
    @GetMapping("/getContactById")
    public ContactDTO findById(@RequestParam Integer id) {
    	System.out.println("running get by id");
    	return contactService.getContactById(id);
    	
    }
}
