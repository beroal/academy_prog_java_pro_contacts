package ua.in.beroal.academy.prog.pro.contacts.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.util.function.Consumer;
import java.util.function.Function;
import ua.in.beroal.academy.prog.pro.contacts.EntityWriteMode;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactReq;
import ua.in.beroal.academy.prog.pro.contacts.dto.DtoException;
import static ua.in.beroal.academy.prog.pro.contacts.model.Util.setFromDto;

@Entity
public class Contact {

    @Id
    @GeneratedValue
    private int id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(nullable = false)
    private ContactList contactList;

    @Column(nullable = false)
    private String name;

    private Long phone;

    private String email;

    public Contact() {
    }

    public Contact(ContactList contactList, String name, Long phone, String email) {
        this.contactList = contactList;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ContactList getContactList() {
        return contactList;
    }

    public void setContactList(ContactList contactList) {
        this.contactList = contactList;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Contact setFrom(ContactReq a, EntityWriteMode w, Function<Integer, ContactList> findById) throws DtoException {
        final Consumer<Integer> setNullableContactList = contactListId
                -> setContactList(contactListId == null ? null : findById.apply(contactListId));
        setFromDto(w, a.getContactListId(), setNullableContactList);
        setFromDto(w, a.getName(), this::setName);
        setFromDto(w, a.getPhone(), this::setPhone);
        setFromDto(w, a.getEmail(), this::setEmail);
        return this;
    }
}
