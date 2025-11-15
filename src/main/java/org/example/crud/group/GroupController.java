package org.example.crud.group;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/groups")
@CrossOrigin("*")
public class GroupController {

    private final GroupService service;

    public GroupController(GroupService service) {
        this.service = service;
    }

    public static class GroupDto {
        public String name;
        public String description;
    }

    @PostMapping
    public ResponseEntity<GroupRecord> create(@RequestBody GroupDto dto) {
        var created = service.create(dto.name, dto.description);
        return ResponseEntity.created(URI.create("/api/groups/" + created.id()))
                .body(created);
    }

    @GetMapping("/{id}")
    public GroupRecord read(@PathVariable UUID id) {
        return service.read(id);
    }

    @PutMapping("/{id}")
    public GroupRecord update(@PathVariable UUID id, @RequestBody GroupDto dto) {
        return service.update(id, dto.name, dto.description);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<GroupRecord> list() {
        return service.list();
    }
}
