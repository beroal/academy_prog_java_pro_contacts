package ua.in.beroal.academy.prog.pro.contacts.restcontroller;

import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactReq;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactResp;
import ua.in.beroal.academy.prog.pro.contacts.dto.DtoException;
import ua.in.beroal.academy.prog.pro.contacts.service.ContactService;

@RestController
@RequestMapping("contacts")
public class ContactRestController {

    private final ContactService service;

    public ContactRestController(ContactService service) {
        this.service = service;
    }

    @GetMapping("search")
    public List<ContactResp> search(@RequestParam String name) {
        return service.byName(name);
    }

    @PostMapping
    public ContactResp insert(@RequestBody ContactReq contact) throws Exception {
        try {
            return service.insert(contact);
        } catch (Throwable ex) {
            throw ex;
        }
    }

    @PutMapping("{id}")
    public ContactResp update(
            @PathVariable int id,
            @RequestBody ContactReq contact
    ) throws DtoException, NotFoundException {
        try {
            return service.update(id, contact);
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
