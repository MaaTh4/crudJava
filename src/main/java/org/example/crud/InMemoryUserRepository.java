package org.example.crud;

import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryUserRepository implements UserRepository {

    private final Map<UUID, UserRecord> database = new HashMap<>();

    @Override
    public UserRecord save(UserRecord user) {
        database.put(user.getId(), user);
        return user;
    }

    @Override
    public Optional<UserRecord> findById(UUID id) {
        return Optional.ofNullable(database.get(id));
    }

    @Override
    public List<UserRecord> findAll() {
        return new ArrayList<>(database.values());
    }

    @Override
    public void delete(UUID id) {
        database.remove(id);
    }

    @Override
    public Optional<UserRecord> findByEmail(String email) {
        return database.values()
                .stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
}
