package com.roshan.portfolio.blog.Controller;

import com.roshan.portfolio.blog.Service.ContactService;
import com.roshan.portfolio.blog.Repository.ContactRepository;
import com.roshan.portfolio.blog.entity.Contact;
import com.roshan.portfolio.blog.dto.response.ContactResponse;
import com.roshan.portfolio.blog.mapper.ContactMapper;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    private final ContactService contactService;
    private final ContactRepository contactRepository;

    public ContactController(
            ContactService contactService,
            ContactRepository contactRepository) {
        this.contactService = contactService;
        this.contactRepository = contactRepository;
    }

    @PostMapping
    public ResponseEntity<ContactResponse> saveContact(
            @RequestBody Contact contact) {

        ContactResponse response = ContactMapper.toResponse(
                contactService.saveContact(contact)
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public Page<ContactResponse> getContacts(
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        return contactService.getAllContacts(pageable)
                .map(ContactMapper::toResponse);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteContact(
            @PathVariable Long id) {

        contactRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}