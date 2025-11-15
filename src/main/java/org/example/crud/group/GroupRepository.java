package org.example.crud.group;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface GroupRepository {
    GroupRecord save(GroupRecord g);
    Optional<GroupRecord> findById(UUID id);
    List<GroupRecord> findAll();
    void delete(UUID id);
}