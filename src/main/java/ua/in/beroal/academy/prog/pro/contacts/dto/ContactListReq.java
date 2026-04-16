package ua.in.beroal.academy.prog.pro.contacts.dto;

import java.util.Objects;
import java.util.Optional;

public class ContactListReq {

    private Optional<String> title;

    /**
     * Writes {@code null} to all fields.
     *
     * If you create a constructor which receives values for fields, Jackson will call it and pass
     * {@code Optional.empty()} for missing JSON properties. However, the fields of this class corresponding to missing
     * JSON properties must store {@code null}.
     */
    public ContactListReq() {
    }

    public Optional<String> getTitle() {
        return title;
    }

    public void setTitle(Optional<String> title) {
        this.title = title;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 71 * hash + Objects.hashCode(this.title);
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
        final ContactListReq other = (ContactListReq) obj;
        return Objects.equals(this.title, other.title);
    }
}
