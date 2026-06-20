package com.pranathi.photoblg.controller;

import com.pranathi.photoblg.model.Contact;
import com.pranathi.photoblg.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {

    @Autowired
    private ContactService contactService;

    @PostMapping
    public Contact sendMessage(@RequestBody Contact contact) {
        return contactService.saveMessage(contact);
    }

    @GetMapping
    public List<Contact> getAllMessages() {
        return contactService.getAllMessages();
    }
}