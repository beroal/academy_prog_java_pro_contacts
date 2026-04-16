package ua.in.beroal.academy.prog.pro.contacts.restcontroller;

import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactListReq;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactListResp;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactResp;
import ua.in.beroal.academy.prog.pro.contacts.dto.DtoException;
import ua.in.beroal.academy.prog.pro.contacts.service.ContactListService;

@RestController
@RequestMapping("contact-lists")
public class ContactListRestController {

    private final ContactListService service;

    public ContactListRestController(ContactListService service) {
        this.service = service;
    }

    @GetMapping
    public List<ContactListResp> select() {
        List<ContactListResp> select = service.select().stream().map(ContactListResp::new).toList();
        return select;
    }

    @GetMapping("{id}/contacts")
    public List<ContactResp> selectContacts(@PathVariable int id) {
        return service.selectContacts(id).stream().map(ContactResp::new).toList();
    }

    @PostMapping
    public ContactListResp insert(@RequestBody ContactListReq contactList) throws DtoException {
        return service.insert(contactList);
    }

    @PutMapping("{id}")
    public ContactListResp update(
            @PathVariable int id,
            @RequestBody ContactListReq contactList
    ) throws DtoException, NotFoundException {
        try {
            return service.update(id, contactList);
        } catch (jakarta.persistence.EntityNotFoundException ex) {
            throw new NotFoundException(ex);
        }
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable int id) throws NotFoundException {
        try {
            service.delete(id);
        } catch (org.springframework.orm.ObjectOptimisticLockingFailureException ex) {
            throw new NotFoundException(ex);
        }
    }
}
