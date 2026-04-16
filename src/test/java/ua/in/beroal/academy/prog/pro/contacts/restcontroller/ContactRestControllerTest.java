package ua.in.beroal.academy.prog.pro.contacts.restcontroller;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import tools.jackson.databind.JsonNode;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactListResp;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactReq;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactResp;
import static ua.in.beroal.academy.prog.pro.contacts.restcontroller.BaseTest.contactListOf;
import static ua.in.beroal.academy.prog.pro.contacts.restcontroller.BaseTest.objectMapper;
import static ua.in.beroal.academy.prog.pro.contacts.restcontroller.BaseTest.restTemplate;

public class ContactRestControllerTest extends BaseTest {

    private static void assertListsEquals(List<ContactResp> a0, List<ContactResp> a1) {
        a0.sort(Comparator.comparing(ContactResp::getId));
        a1.sort(Comparator.comparing(ContactResp::getId));
        assertEquals(a0, a1);
    }

    private String contactsInListEndpoint(int contactListId) {
        return contactListEndpoint(contactListId) + "/contacts";
    }

    private String contactsEndpoint() {
        return pathToEndpoint("/contacts");
    }

    private String contactEndpoint(int id) {
        return String.format("%s/%d", contactsEndpoint(), id);
    }

    private List<ContactResp> getContactsInList(int contactListId) {
        var respType = new ParameterizedTypeReference<List<ContactResp>>() {
        };
        var resp = restTemplate.exchange(
                contactsInListEndpoint(contactListId),
                HttpMethod.GET,
                HttpEntity.EMPTY,
                respType
        );
        assertEquals(HttpStatus.OK, resp.getStatusCode());
        return resp.getBody();
    }

    @Test
    public void testSelectEmpty() {
        ContactListResp contactList = insertContactListDto(contactListOf(Optional.of("work")));
        assertTrue(getContactsInList(contactList.getId()).isEmpty());
    }

    ContactResp insertContactDto(ContactReq dto) {
        JsonNode reqJson = contactToJson(objectMapper, dto);
        ContactResp resp = restTemplate.postForObject(contactsEndpoint(), reqJson, ContactResp.class);
        assertEquals(dto, contactFromResp(resp));
        return resp;
    }

    @Test
    public void testInsert() {
        ContactListResp contactList = insertContactListDto(contactListOf(Optional.of("work")));
        insertContactDto(contactOf(
                Optional.of(contactList.getId()),
                Optional.of("kwu rekglwjr&*(e2134_`1oigjewrlijgeoruig"),
                Optional.of(-349875930854L),
                Optional.of("ieurhg.393f2833@yahoo.com")
        ));
    }

    @Test
    public void testInsertNullContactListId() {
        JsonNode reqJson = contactToJson(objectMapper, contactOf(
                Optional.empty(),
                Optional.of("Vince"),
                Optional.of(493334854L),
                Optional.of("vince@yahoo.com")
        ));
        var resp = restTemplate.postForEntity(contactsEndpoint(), reqJson, ContactResp.class);
        assertEquals(HttpStatus.BAD_REQUEST, resp.getStatusCode());
    }

    @Test
    public void testInsertInvalidContactListId() {
        ContactListResp contactList = insertContactListDto(contactListOf(Optional.of("work")));
        JsonNode reqJson = contactToJson(objectMapper, contactOf(
                Optional.of(contactList.getId() + 1),
                Optional.of("Vince"),
                Optional.of(493334854L),
                Optional.of("vince@yahoo.com")
        ));
        var resp = restTemplate.postForEntity(contactsEndpoint(), reqJson, ContactResp.class);
        assertEquals(HttpStatus.BAD_REQUEST, resp.getStatusCode());
    }

    @Test
    public void testInsertNullName() {
        ContactListResp contactList = insertContactListDto(contactListOf(Optional.of("work")));
        JsonNode reqJson = contactToJson(objectMapper, contactOf(
                Optional.of(contactList.getId()),
                Optional.empty(),
                Optional.of(493334854L),
                Optional.of("vince@yahoo.com")
        ));
        var resp = restTemplate.postForEntity(contactsEndpoint(), reqJson, ContactResp.class);
        assertEquals(HttpStatus.BAD_REQUEST, resp.getStatusCode());
    }

    @Test
    public void testInsertNullPhone() {
        ContactListResp contactList = insertContactListDto(contactListOf(Optional.of("work")));
        JsonNode reqJson = contactToJson(objectMapper, contactOf(
                Optional.of(contactList.getId()),
                Optional.of("Vince"),
                Optional.empty(),
                Optional.of("vince@yahoo.com")
        ));
        var resp = restTemplate.postForEntity(contactsEndpoint(), reqJson, ContactResp.class);
        assertEquals(HttpStatus.OK, resp.getStatusCode());
    }

    @Test
    public void testInsertNullEmail() {
        ContactListResp contactList = insertContactListDto(contactListOf(Optional.of("work")));
        JsonNode reqJson = contactToJson(objectMapper, contactOf(
                Optional.of(contactList.getId()),
                Optional.of("Vince"),
                Optional.of(493334854L),
                Optional.empty()
        ));
        var resp = restTemplate.postForEntity(contactsEndpoint(), reqJson, ContactResp.class);
        assertEquals(HttpStatus.OK, resp.getStatusCode());
    }

    @Test
    public void testInsertAbsentEmail() {
        ContactListResp contactList = insertContactListDto(contactListOf(Optional.of("work")));
        JsonNode reqJson = contactToJson(objectMapper, contactOf(
                Optional.of(contactList.getId()),
                Optional.of("Vince"),
                Optional.of(493334854L),
                null
        ));
        var resp = restTemplate.postForEntity(contactsEndpoint(), reqJson, ContactResp.class);
        assertEquals(HttpStatus.BAD_REQUEST, resp.getStatusCode());
    }

    @Test
    public void testInsertManyAndSelect() {
        ContactListResp contactList = insertContactListDto(contactListOf(Optional.of("work")));
        var a0 = new ArrayList(List.of(
                insertContactDto(contactOf(
                        Optional.of(contactList.getId()),
                        Optional.of("Vince"),
                        Optional.of(2335487584L),
                        Optional.of("vince@microsoft.com")
                )),
                insertContactDto(contactOf(
                        Optional.of(contactList.getId()),
                        Optional.of("John"),
                        Optional.of(9221354L),
                        Optional.empty()
                )),
                insertContactDto(contactOf(
                        Optional.of(contactList.getId()),
                        Optional.of("Robert"),
                        Optional.empty(),
                        Optional.of("vince@linux.com")
                ))
        ));
        assertListsEquals(a0, getContactsInList(contactList.getId()));
    }

    @Test
    public void testUpdate() {
        ContactListResp contactList = insertContactListDto(contactListOf(Optional.of("work")));
        var e0 = insertContactDto(contactOf(
                Optional.of(contactList.getId()),
                Optional.of("John"),
                Optional.of(9221354L),
                Optional.empty()
        ));
        var e1 = insertContactDto(contactOf(
                Optional.of(contactList.getId()),
                Optional.of("Robert"),
                Optional.empty(),
                Optional.of("vince@linux.com")
        ));

        final String newName = "Bob";
        final long newPhone = 2994735891L;
        JsonNode reqJson = contactToJson(
                objectMapper,
                contactOf(
                        null,
                        Optional.of(newName),
                        Optional.of(newPhone),
                        null
                )
        );
        var resp = restTemplate.exchange(contactEndpoint(e1.getId()),
                HttpMethod.PUT,
                new HttpEntity(reqJson),
                ContactResp.class
        );
        assertEquals(HttpStatus.OK, resp.getStatusCode());
        var e11 = resp.getBody();
        assertEquals(contactList, e11.getContactList());
        assertEquals(newName, e11.getName());
        assertEquals(newPhone, e11.getPhone());
        assertEquals(e1.getEmail(), e11.getEmail());
        assertListsEquals(new ArrayList(List.of(e0, e11)), getContactsInList(contactList.getId()));
    }

    @Test
    public void testUpdateAbsentRecord() {
        ContactListResp contactList = insertContactListDto(contactListOf(Optional.of("work")));
        var e0 = insertContactDto(contactOf(
                Optional.of(contactList.getId()),
                Optional.of("John"),
                Optional.of(9221354L),
                Optional.empty()
        ));
        JsonNode reqJson = contactToJson(
                objectMapper,
                contactOf(
                        null,
                        Optional.of("Donald"),
                        Optional.of(1328926L),
                        null
                )
        );
        var resp = restTemplate.exchange(contactEndpoint(e0.getId() + 1),
                HttpMethod.PUT,
                new HttpEntity(reqJson),
                ContactResp.class
        );
        assertEquals(HttpStatus.NOT_FOUND, resp.getStatusCode());
    }

    @Test
    public void testDelete() {
        ContactListResp contactList = insertContactListDto(contactListOf(Optional.of("work")));
        var e0 = insertContactDto(contactOf(
                Optional.of(contactList.getId()),
                Optional.of("John"),
                Optional.of(9221354L),
                Optional.empty()
        ));
        var e1 = insertContactDto(contactOf(
                Optional.of(contactList.getId()),
                Optional.of("Robert"),
                Optional.empty(),
                Optional.of("vince@linux.com")
        ));
        restTemplate.delete(contactEndpoint(e0.getId()));
        assertListsEquals(new ArrayList(List.of(e1)), getContactsInList(contactList.getId()));
    }

    @Test
    public void testDeleteAbsentRecord() {
        ContactListResp contactList = insertContactListDto(contactListOf(Optional.of("work")));
        var e0 = insertContactDto(contactOf(
                Optional.of(contactList.getId()),
                Optional.of("John"),
                Optional.of(9221354L),
                Optional.empty()
        ));
        var resp = restTemplate.exchange(
                contactListEndpoint(e0.getId() + 1),
                HttpMethod.DELETE,
                HttpEntity.EMPTY,
                String.class
        );
        assertEquals(HttpStatus.NOT_FOUND, resp.getStatusCode());
    }
}
