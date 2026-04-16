package ua.in.beroal.academy.prog.pro.contacts.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.in.beroal.academy.prog.pro.contacts.EntityWriteMode;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactReq;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactResp;
import ua.in.beroal.academy.prog.pro.contacts.dto.DtoException;
import ua.in.beroal.academy.prog.pro.contacts.model.Contact;
import ua.in.beroal.academy.prog.pro.contacts.repo.ContactListRepo;
import ua.in.beroal.academy.prog.pro.contacts.repo.ContactRepo;

@Service
@Transactional
public class ContactService {

    private final ContactRepo repo;
    private final ContactListRepo contactListRepo;

    public ContactService(ContactRepo repo, ContactListRepo contactListRepo) {
        this.repo = repo;
        this.contactListRepo = contactListRepo;
    }

    @Transactional(readOnly = true)
    public List<ContactResp> byName(String name) {
        return repo.byName(name).stream().map(ContactResp::new).toList();
    }

    public ContactResp insert(ContactReq contactDto) throws DtoException {
        Contact contact = new Contact().setFrom(contactDto, EntityWriteMode.INSERT, contactListRepo::findRefById);
        repo.saveAndFlush(contact);
        return new ContactResp(contact);
    }

    public ContactResp update(int id, ContactReq contactDto) throws DtoException {
        Contact contact = repo.findRefById(id)
                .setFrom(contactDto, EntityWriteMode.UPDATE, contactListRepo::findRefById);
        return new ContactResp(contact);
    }

    public void delete(int id) {
        repo.deleteRef(id);
    }
}
