package ua.in.beroal.academy.prog.pro.contacts.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;
import ua.in.beroal.academy.prog.pro.contacts.EntityWriteMode;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactListReq;
import ua.in.beroal.academy.prog.pro.contacts.dto.DtoException;
import static ua.in.beroal.academy.prog.pro.contacts.model.Util.setFromDto;

@Entity
public class ContactList {

    @Id
    @GeneratedValue
    private int id;

    @Column(nullable = false)
    private String title;

    @OneToMany(mappedBy = "contactList")
    private List<Contact> contacts;

    public ContactList() {
    }

    public ContactList(String title) {
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }

    public ContactList setFrom(ContactListReq a, EntityWriteMode w) throws DtoException {
        setFromDto(w, a.getTitle(), this::setTitle);
        return this;
    }
}
