package ua.in.beroal.academy.prog.pro.contacts.repo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;
import ua.in.beroal.academy.prog.pro.contacts.model.Contact;

@Component
public class ContactRepoMoreImpl implements ContactRepoMore {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Contact findRefById(int id) {
        return entityManager.getReference(Contact.class, id);
    }

    @Override
    public void deleteRef(int id) {
        entityManager.remove(findRefById(id));
    }
}
