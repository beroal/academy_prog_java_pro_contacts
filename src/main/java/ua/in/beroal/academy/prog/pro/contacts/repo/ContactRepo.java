package ua.in.beroal.academy.prog.pro.contacts.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import ua.in.beroal.academy.prog.pro.contacts.model.Contact;

public interface ContactRepo extends JpaRepository<Contact, Integer>, ContactRepoMore {

    List<Contact> findByContactListId(int contactListId);

    @Query("select a from Contact a where name like :name")
    List<Contact> byName(String name);

    /**
     * Efficient version of {@link JpaRepository#deleteAll()}.
     *
     * For some reason, {@link JpaRepository#deleteAll()} executes a lot of "select" and "delete" SQL requests for
     * individual records.
     */
    @Modifying
    @Query("delete from Contact")
    void deleteAllEfficient();
}
