package dev.tukaram.BootApplicaton.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import dev.tukaram.BootApplicaton.entity.Contact;
@Repository
public interface ContactRepository extends CrudRepository<Contact, Integer> {

}
