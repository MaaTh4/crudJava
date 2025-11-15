package crud;

import org.example.crud.Application;
import org.example.crud.UserRecord;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(
        classes = Application.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class UserControllerIT {

    @Autowired
    TestRestTemplate rest;

    @Test
    void fullCrudFlow() {

        // CREATE
        Map<String,Object> dto = Map.of(
                "name", "Matheus",
                "email", "m@x.com",
                "age", 22
        );

        ResponseEntity<UserRecord> createResp =
                rest.postForEntity("/api/users", dto, UserRecord.class);

        assertEquals(201, createResp.getStatusCodeValue());
        assertNotNull(createResp.getBody());
        UUID id = createResp.getBody().getId();


        // READ
        UserRecord read = rest.getForObject("/api/users/" + id, UserRecord.class);
        assertEquals("Matheus", read.getName());


        // UPDATE
        Map<String,Object> upd = Map.of("name", "NovoNome");

        rest.put("/api/users/" + id, upd);

        UserRecord updated = rest.getForObject("/api/users/" + id, UserRecord.class);
        assertEquals("NovoNome", updated.getName());


        // DELETE
        rest.delete("/api/users/" + id);

        ResponseEntity<String> readAfterDelete =
                rest.getForEntity("/api/users/" + id, String.class);

        assertEquals(500, readAfterDelete.getStatusCodeValue()); // NoSuchElement
    }
}