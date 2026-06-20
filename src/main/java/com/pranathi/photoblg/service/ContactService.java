package com.pranathi.photoblg.service;

import com.pranathi.photoblg.model.Contact;
import com.pranathi.photoblg.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    public Contact saveMessage(Contact contact) {
        contact.setSentAt(LocalDateTime.now());
        return contactRepository.save(contact);
    }

    public List<Contact> getAllMessages() {
        return contactRepository.findAll();
    }
}