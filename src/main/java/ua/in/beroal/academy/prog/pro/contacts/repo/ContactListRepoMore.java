package ua.in.beroal.academy.prog.pro.contacts.repo;

import ua.in.beroal.academy.prog.pro.contacts.model.ContactList;

interface ContactListRepoMore {

    ContactList findRefById(int id);
    void deleteRef(int id);
}
