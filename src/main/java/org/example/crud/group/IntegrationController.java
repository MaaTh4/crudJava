package org.example.crud.group;

import org.example.crud.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/integration")
public class IntegrationController {

    private final UserService userService;
    private final GroupService groupService;

    public IntegrationController(UserService u, GroupService g) {
        this.userService = u;
        this.groupService = g;
    }

    public static class AssignDto {
        public UUID userId;
        public UUID groupId;
    }

    @PostMapping("/assign")
    public ResponseEntity<String> assignUserToGroup(@RequestBody AssignDto dto) {

        var user = userService.read(dto.userId);
        var group = groupService.read(dto.groupId);

        return ResponseEntity.ok("Usuário " + user.getName() +
                " atribuído ao grupo " + group.name());
    }
}