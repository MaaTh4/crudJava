package org.example.crud.group;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class GroupService {

    private final GroupRepository repo;

    public GroupService(GroupRepository repo) {
        this.repo = repo;
    }

    public GroupRecord create(String name, String description) {
        return repo.save(new GroupRecord(UUID.randomUUID(), name, description));
    }

    public GroupRecord read(UUID id) {
        return repo.findById(id).orElseThrow();
    }

    public GroupRecord update(UUID id, String name, String description) {
        GroupRecord g = read(id);
        return repo.save(new GroupRecord(
                g.id(),
                name != null ? name : g.name(),
                description != null ? description : g.description()
        ));
    }

    public void delete(UUID id) { repo.delete(id); }

    public List<GroupRecord> list() { return repo.findAll(); }
}
