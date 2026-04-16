package ua.in.beroal.academy.prog.pro.contacts.restcontroller;

import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.web.client.ResponseErrorHandler;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactListReq;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactListResp;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactReq;
import ua.in.beroal.academy.prog.pro.contacts.dto.ContactResp;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class BaseTest {

    protected static final ObjectMapper objectMapper;
    protected static final RestTemplate restTemplate;

    @LocalServerPort
    protected int port;

    static {
        objectMapper = new ObjectMapper();

        RestTemplate restTemplate1 = new RestTemplate();
        restTemplate1.setErrorHandler(new ResponseErrorHandler() {
            @Override
            public boolean hasError(ClientHttpResponse response) {
                return false;
            }
        });
        restTemplate = restTemplate1;
    }

    public static ContactListReq contactListOf(Optional<String> title) {
        ContactListReq r = new ContactListReq();
        r.setTitle(title);
        return r;
    }

    public static ContactListReq contactListFromResp(ContactListResp contactList) {
        return contactListOf(Optional.ofNullable(contactList.getTitle()));
    }

    public static JsonNode contactListToJson(ObjectMapper objectMapper, ContactListReq contactList) {
        ObjectNode r = objectMapper.createObjectNode();
        {
            Optional<String> field = contactList.getTitle();
            if (field != null) {
                r.put("title", field.orElse(null));
            }
        }
        return r;
    }

    public static ContactReq contactOf(
            Optional<Integer> contactListId,
            Optional<String> name,
            Optional<Long> phone,
            Optional<String> email
    ) {
        ContactReq r = new ContactReq();
        r.setContactListId(contactListId);
        r.setName(name);
        r.setPhone(phone);
        r.setEmail(email);
        return r;
    }

    public static ContactReq contactFromResp(ContactResp contact) {
        return contactOf(
                Optional.ofNullable(contact.getContactList().getId()),
                Optional.ofNullable(contact.getName()),
                Optional.ofNullable(contact.getPhone()),
                Optional.ofNullable(contact.getEmail())
        );
    }

    public static JsonNode contactToJson(ObjectMapper objectMapper, ContactReq contact) {
        ObjectNode r = objectMapper.createObjectNode();
        {
            Optional<Integer> field = contact.getContactListId();
            if (field != null) {
                r.put("contactListId", field.orElse(null));
            }
        }
        {
            Optional<String> field = contact.getName();
            if (field != null) {
                r.put("name", field.orElse(null));
            }
        }
        {
            Optional<Long> field = contact.getPhone();
            if (field != null) {
                r.put("phone", field.orElse(null));
            }
        }
        {
            Optional<String> field = contact.getEmail();
            if (field != null) {
                r.put("email", field.orElse(null));
            }
        }
        return r;
    }

    protected String pathToEndpoint(String path) {
        return String.format("http://127.0.0.1:%d%s", port, path);
    }

    @BeforeEach
    public void setUp() {
        restTemplate.put(pathToEndpoint("/clear"), null);
    }

    protected String contactListsEndpoint() {
        return pathToEndpoint("/contact-lists");
    }

    protected String contactListEndpoint(int id) {
        return String.format("%s/%d", contactListsEndpoint(), id);
    }

    protected ContactListResp insertContactListDto(ContactListReq dto) {
        JsonNode reqJson = contactListToJson(objectMapper, dto);
        ContactListResp resp = restTemplate.postForObject(contactListsEndpoint(), reqJson, ContactListResp.class);
        assertEquals(dto, contactListFromResp(resp));
        return resp;
    }
}
