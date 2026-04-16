package ua.in.beroal.academy.prog.pro.contacts.repo;

import ua.in.beroal.academy.prog.pro.contacts.model.Contact;

public interface ContactRepoMore {

    Contact findRefById(int id);
    void deleteRef(int id);
}
