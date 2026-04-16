package ua.in.beroal.academy.prog.pro.contacts.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.in.beroal.academy.prog.pro.contacts.EntityWriteMode;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactListReq;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactListResp;
import ua.in.beroal.academy.prog.pro.contacts.dto.DtoException;
import ua.in.beroal.academy.prog.pro.contacts.model.Contact;
import ua.in.beroal.academy.prog.pro.contacts.model.ContactList;
import ua.in.beroal.academy.prog.pro.contacts.repo.ContactListRepo;
import ua.in.beroal.academy.prog.pro.contacts.repo.ContactRepo;

@Service
@Transactional
public class ContactListService {

    private final ContactListRepo repo;
    private final ContactRepo contactRepo;

    public ContactListService(ContactListRepo repo, ContactRepo contactRepo) {
        this.repo = repo;
        this.contactRepo = contactRepo;
    }

    @Transactional(readOnly = true)
    public List<ContactList> select() {
        return repo.findAllOrdered();
    }

    @Transactional(readOnly = true)
    public List<Contact> selectContacts(int id) {
        return contactRepo.findByContactListId(id);
    }

    public ContactListResp insert(ContactListReq contactListDto) throws DtoException {
        ContactList contactList = new ContactList().setFrom(contactListDto, EntityWriteMode.INSERT);
        repo.saveAndFlush(contactList);
        return new ContactListResp(contactList);
    }

    public ContactListResp update(int id, ContactListReq contactListDto) throws DtoException {
        return new ContactListResp(repo.findRefById(id).setFrom(contactListDto, EntityWriteMode.UPDATE));
    }

    public void delete(int id) {
        repo.deleteRef(id);
    }
}
