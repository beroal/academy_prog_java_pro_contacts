package ua.in.beroal.academy.prog.pro.contacts.dto;

import java.util.Objects;
import ua.in.beroal.academy.prog.pro.contacts.model.ContactList;

public class ContactListResp {

    private int id;
    private String title;

    public ContactListResp() {
    }

    public ContactListResp(ContactList contactList) {
        id = contactList.getId();
        title = contactList.getTitle();
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 59 * hash + this.id;
        hash = 59 * hash + Objects.hashCode(this.title);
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
        final ContactListResp other = (ContactListResp) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.title, other.title);
    }
}
