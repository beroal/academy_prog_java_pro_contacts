package ua.in.beroal.academy.prog.pro.contacts.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.in.beroal.academy.prog.pro.contacts.repo.ContactListRepo;
import ua.in.beroal.academy.prog.pro.contacts.repo.ContactRepo;

@Service
@Transactional
public class RootService {

    private final ContactRepo contactRepo;
    private final ContactListRepo contactListRepo;

    public RootService(ContactRepo contactRepo, ContactListRepo contactListRepo) {
        this.contactRepo = contactRepo;
        this.contactListRepo = contactListRepo;
    }

    public void deleteAll() {
        contactRepo.deleteAllEfficient();
        contactListRepo.deleteAllEfficient();
    }
}
