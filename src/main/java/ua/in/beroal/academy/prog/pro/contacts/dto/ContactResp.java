package ua.in.beroal.academy.prog.pro.contacts.dto;

import java.util.Objects;
import ua.in.beroal.academy.prog.pro.contacts.model.Contact;

public class ContactResp {

    private int id;
    private ContactListResp contactList;
    private String name;
    private Long phone;
    private String email;

    public ContactResp() {
    }

    public ContactResp(Contact contact) {
        id = contact.getId();
        contactList = new ContactListResp(contact.getContactList());
        name = contact.getName();
        phone = contact.getPhone();
        email = contact.getEmail();
    }

    public int getId() {
        return id;
    }

    public ContactListResp getContactList() {
        return contactList;
    }

    public String getName() {
        return name;
    }

    public Long getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 43 * hash + this.id;
        hash = 43 * hash + Objects.hashCode(this.contactList);
        hash = 43 * hash + Objects.hashCode(this.name);
        hash = 43 * hash + Objects.hashCode(this.phone);
        hash = 43 * hash + Objects.hashCode(this.email);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ContactResp other = (ContactResp) obj;
        if (this.id != other.id) {
            return false;
        }
        if (!Objects.equals(this.name, other.name)) {
            return false;
        }
        if (!Objects.equals(this.email, other.email)) {
            return false;
        }
        if (!Objects.equals(this.contactList, other.contactList)) {
            return false;
        }
        return Objects.equals(this.phone, other.phone);
    }
}
