package ua.in.beroal.academy.prog.pro.contacts;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ua.in.beroal.academy.prog.pro.contacts.model.Contact;
import ua.in.beroal.academy.prog.pro.contacts.model.ContactList;
import ua.in.beroal.academy.prog.pro.contacts.repo.ContactListRepo;
import ua.in.beroal.academy.prog.pro.contacts.repo.ContactRepo;

@Component
public class DemoData {

    private final ContactListRepo contactListRepo;
    private final ContactRepo contactRepo;

    public DemoData(ContactListRepo repo, ContactRepo contactRepo) {
        this.contactListRepo = repo;
        this.contactRepo = contactRepo;
    }

    @Transactional
    public void insert() {
        ContactList work = new ContactList("work");
        ContactList family = new ContactList("family");
        ContactList health = new ContactList("health");
        ContactList alien = new ContactList("alien");

        contactListRepo.save(work);
        contactListRepo.save(family);
        contactListRepo.save(health);
        contactListRepo.save(alien);

        contactRepo.save(new Contact(work, "John Doe", 1234567890L, "john.doe@example.com"));
        contactRepo.save(new Contact(work, "Alice", 380501234567L, "alice@gmail.com"));
        contactRepo.save(new Contact(work, "Bob Smith", 9876543210L, "bob_smith@yahoo.com"));
        contactRepo.save(new Contact(work, "Charlie Brown", 5551234567L, "charlie@peanuts.com"));
        contactRepo.save(new Contact(work, "David Miller", 441234567890L, "david.miller@outlook.com"));
        contactRepo.save(new Contact(work, "Eva Green", 33123456789L, "eva.green@mail.com"));

        contactRepo.save(new Contact(health, "Frank White", 4915123456789L, "frank.white@test.de"));
        contactRepo.save(new Contact(health, "Grace Lee", 821012345678L, "grace.lee@naver.com"));
        contactRepo.save(new Contact(health, "Hiro Tanaka", 81312345678L, "hiro.tanaka@jp.co"));
        contactRepo.save(new Contact(health, "Ivan Petrov", 74951234567L, "ivan.petrov@mail.ru"));
        contactRepo.save(new Contact(health, "User One", 1000000000L, "user1@test.com"));
        contactRepo.save(new Contact(health, "User Two", 2000000000L, "user2@test.com"));
        contactRepo.save(new Contact(health, "Test User", 9999999999L, "test.user+demo@gmail.com"));

        contactRepo.save(new Contact(family, "María García", 34600123456L, "maria.garcia@correo.es"));
        contactRepo.save(new Contact(family, "Liam O'Connor", 353851234567L, "liam.oconnor@ie.ie"));
        contactRepo.save(new Contact(family, "Zoë Kravitz", 12125551234L, "zoe.kravitz@example.com"));
        contactRepo.save(new Contact(family, "Renée Dupont", 33612345678L, "renee.dupont@fr.fr"));
    }
}
