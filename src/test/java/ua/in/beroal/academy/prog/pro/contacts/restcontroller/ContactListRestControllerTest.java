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

public class ContactListRestControllerTest extends BaseTest {

    private static void assertListsEquals(List<ContactListResp> a0, List<ContactListResp> a1) {
        a0.sort(Comparator.comparing(ContactListResp::getId));
        a1.sort(Comparator.comparing(ContactListResp::getId));
        assertEquals(a0, a1);
    }

    private List<ContactListResp> getContactLists() {
        var respType = new ParameterizedTypeReference<List<ContactListResp>>() {
        };
        var resp = restTemplate.exchange(contactListsEndpoint(), HttpMethod.GET, HttpEntity.EMPTY, respType);
        assertEquals(HttpStatus.OK, resp.getStatusCode());
        return resp.getBody();
    }

    @Test
    public void testSelectEmpty() {
        assertTrue(getContactLists().isEmpty());
    }

    @Test
    public void testInsert() {
        insertContactListDto(contactListOf(Optional.of("travel")));
    }

    @Test
    public void testInsertNullField() {
        JsonNode reqJson = contactListToJson(objectMapper, contactListOf(Optional.empty()));
        var resp = restTemplate.postForEntity(contactListsEndpoint(), reqJson, ContactListResp.class);
        assertEquals(HttpStatus.BAD_REQUEST, resp.getStatusCode());
    }

    @Test
    public void testInsertAbsentField() {
        JsonNode reqJson = contactListToJson(objectMapper, contactListOf(null));
        var resp = restTemplate.postForEntity(contactListsEndpoint(), reqJson, ContactListResp.class);
        assertEquals(HttpStatus.BAD_REQUEST, resp.getStatusCode());
    }

    @Test
    public void testInsertManyAndSelect() {
        var a0 = new ArrayList(List.of(
                insertContactListDto(contactListOf(Optional.of("travel"))),
                insertContactListDto(contactListOf(Optional.of("gbr2678*&nui"))),
                insertContactListDto(contactListOf(Optional.of(""))),
                insertContactListDto(contactListOf(Optional.of("Abc"))),
                insertContactListDto(contactListOf(Optional.of("Abc")))
        ));
        assertListsEquals(a0, getContactLists());
    }

    @Test
    public void testUpdate() {
        var e0 = insertContactListDto(contactListOf(Optional.of("travel")));
        var e1 = insertContactListDto(contactListOf(Optional.of("gbr2678*&nui")));
        var e2 = insertContactListDto(contactListOf(Optional.of("fishing")));

        final String newTitle = "work";
        JsonNode reqJson = contactListToJson(objectMapper, contactListOf(Optional.of(newTitle)));
        var resp = restTemplate.exchange(contactListEndpoint(e1.getId()),
                HttpMethod.PUT,
                new HttpEntity(reqJson),
                ContactListResp.class
        );
        assertEquals(HttpStatus.OK, resp.getStatusCode());
        var e11 = resp.getBody();
        assertEquals(newTitle, e11.getTitle());
        assertListsEquals(new ArrayList(List.of(e0, e11, e2)), getContactLists());
    }

    @Test
    public void testUpdateNullField() {
        var e0 = insertContactListDto(contactListOf(Optional.of("travel")));
        JsonNode reqJson = contactListToJson(objectMapper, contactListOf(Optional.empty()));
        var resp = restTemplate.exchange(contactListEndpoint(e0.getId()),
                HttpMethod.PUT,
                new HttpEntity(reqJson),
                ContactListResp.class
        );
        assertEquals(HttpStatus.BAD_REQUEST, resp.getStatusCode());
    }

    @Test
    public void testUpdateAbsentField() {
        var e0 = insertContactListDto(contactListOf(Optional.of("travel")));
        JsonNode reqJson = contactListToJson(objectMapper, contactListOf(null));
        var resp = restTemplate.exchange(contactListEndpoint(e0.getId()),
                HttpMethod.PUT,
                new HttpEntity(reqJson),
                ContactListResp.class
        );
        assertEquals(HttpStatus.OK, resp.getStatusCode());
        assertEquals(e0.getTitle(), resp.getBody().getTitle());
    }

    @Test
    public void testUpdateAbsentRecord() {
        var e0 = insertContactListDto(contactListOf(Optional.of("travel")));
        JsonNode reqJson = contactListToJson(objectMapper, contactListOf(null));
        var resp = restTemplate.exchange(contactListEndpoint(e0.getId() + 1),
                HttpMethod.PUT,
                new HttpEntity(reqJson),
                ContactListResp.class
        );
        assertEquals(HttpStatus.NOT_FOUND, resp.getStatusCode());
    }

    @Test
    public void testDelete() {
        var e0 = insertContactListDto(contactListOf(Optional.of("travel")));
        var e1 = insertContactListDto(contactListOf(Optional.of("gbr2678*&nui")));
        var e2 = insertContactListDto(contactListOf(Optional.of("fishing")));
        restTemplate.delete(contactListEndpoint(e1.getId()));
        assertListsEquals(new ArrayList(List.of(e0, e2)), getContactLists());
    }

    @Test
    public void testDeleteAbsentRecord() {
        var e0 = insertContactListDto(contactListOf(Optional.of("travel")));
        var resp = restTemplate.exchange(
                contactListEndpoint(e0.getId() + 1),
                HttpMethod.DELETE,
                HttpEntity.EMPTY,
                String.class
        );
        assertEquals(HttpStatus.NOT_FOUND, resp.getStatusCode());
    }
}
