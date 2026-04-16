package ua.in.beroal.academy.prog.pro.contacts.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import ua.in.beroal.academy.prog.pro.contacts.model.ContactList;

public interface ContactListRepo extends JpaRepository<ContactList, Integer>, ContactListRepoMore {

    @Query("select a from ContactList a order by id asc")
    List<ContactList> findAllOrdered();

    /**
     * Efficient version of {@link JpaRepository#deleteAll()}.
     *
     * For some reason, {@link JpaRepository#deleteAll()} executes a lot of "select" and "delete" SQL requests for
     * individual records.
     */
    @Modifying
    @Query("delete from ContactList")
    void deleteAllEfficient();
}
