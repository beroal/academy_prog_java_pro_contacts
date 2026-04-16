package ua.in.beroal.academy.prog.pro.contacts.repo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;
import ua.in.beroal.academy.prog.pro.contacts.model.ContactList;

@Component
public class ContactListRepoMoreImpl implements ContactListRepoMore {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public ContactList findRefById(int id) {
        return entityManager.getReference(ContactList.class, id);
    }

    @Override
    public void deleteRef(int id) {
        entityManager.remove(findRefById(id));
    }
}
