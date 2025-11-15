package org.example.crud;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    UserRecord save(UserRecord user);
    Optional<UserRecord> findById(UUID id);
    List<UserRecord> findAll();
    void delete(UUID id);

    Optional<UserRecord> findByEmail(String email);
}
