package ua.in.beroal.academy.prog.pro.contacts.dto;

import java.util.Objects;
import java.util.Optional;

public class ContactReq {

    private Optional<Integer> contactListId;
    private Optional<String> name;
    private Optional<Long> phone;
    private Optional<String> email;

    public Optional<Integer> getContactListId() {
        return contactListId;
    }

    public void setContactListId(Optional<Integer> contactListId) {
        this.contactListId = contactListId;
    }

    public Optional<String> getName() {
        return name;
    }

    public void setName(Optional<String> name) {
        this.name = name;
    }

    public Optional<Long> getPhone() {
        return phone;
    }

    public void setPhone(Optional<Long> phone) {
        this.phone = phone;
    }

    public Optional<String> getEmail() {
        return email;
    }

    public void setEmail(Optional<String> email) {
        this.email = email;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + Objects.hashCode(this.contactListId);
        hash = 53 * hash + Objects.hashCode(this.name);
        hash = 53 * hash + Objects.hashCode(this.phone);
        hash = 53 * hash + Objects.hashCode(this.email);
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
        final ContactReq other = (ContactReq) obj;
        if (!Objects.equals(this.contactListId, other.contactListId)) {
            return false;
        }
        if (!Objects.equals(this.name, other.name)) {
            return false;
        }
        if (!Objects.equals(this.phone, other.phone)) {
            return false;
        }
        return Objects.equals(this.email, other.email);
    }
}
