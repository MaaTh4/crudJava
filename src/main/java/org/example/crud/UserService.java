package org.example.crud;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public UserRecord create(String name, String email, Integer age) {
        UserRecord u = new UserRecord(UUID.randomUUID(), name, email, age);
        return repo.save(u);
    }

    public UserRecord read(UUID id) {
        return repo.findById(id).orElseThrow();
    }

    public UserRecord update(UUID id, String name, String email, Integer age) {
        UserRecord existing = read(id);
        UserRecord updated = new UserRecord(
                existing.getId(),
                name != null ? name : existing.getName(),
                email != null ? email : existing.getEmail(),
                age != null ? age : existing.getAge()
        );
        return repo.save(updated);
    }

    public void delete(UUID id) {
        repo.delete(id);
    }

    public List<UserRecord> list() {
        return repo.findAll();
    }
}
