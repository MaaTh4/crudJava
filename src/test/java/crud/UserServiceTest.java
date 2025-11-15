package crud;

import org.example.crud.UserRecord;
import org.example.crud.UserRepository;
import org.example.crud.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private UserRepository repo;
    private UserService service;

    @BeforeEach
    void setup() {
        repo = mock(UserRepository.class);
        service = new UserService(repo);
    }

    @Test
    void testCreate() {
        UserRecord expected = new UserRecord(UUID.randomUUID(), "A", "a@example.com", 20);
        when(repo.save(any())).thenReturn(expected);

        UserRecord result = service.create("A", "a@example.com", 20);

        assertEquals(expected, result);
        verify(repo).save(any());
    }

    @Test
    void testReadSuccess() {
        UUID id = UUID.randomUUID();
        UserRecord u = new UserRecord(id, "B", "b@x.com", 26);

        when(repo.findById(id)).thenReturn(Optional.of(u));

        assertEquals(u, service.read(id));
    }

    @Test
    void testReadNotFound() {
        UUID id = UUID.randomUUID();
        when(repo.findById(id)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> service.read(id));
    }

    @Test
    void testUpdate() {
        UUID id = UUID.randomUUID();
        UserRecord existing = new UserRecord(id, "C", "c@x.com", 30);

        when(repo.findById(id)).thenReturn(Optional.of(existing));
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        UserRecord updated = service.update(id, "Novo", null, 99);

        assertEquals("Novo", updated.getName());
        assertEquals("c@x.com", updated.getEmail());
        assertEquals(99, updated.getAge());
    }

    @Test
    void testDelete() {
        UUID id = UUID.randomUUID();

        service.delete(id);

        verify(repo).delete(id);
    }

    @Test
    void testList() {
        List<UserRecord> list = List.of(
                new UserRecord(UUID.randomUUID(), "A", "a@x.com", 20)
        );

        when(repo.findAll()).thenReturn(list);

        assertEquals(list, service.list());
    }
}