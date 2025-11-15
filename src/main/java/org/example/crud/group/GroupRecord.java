package org.example.crud.group;

import java.util.UUID;

public record GroupRecord(UUID id, String name, String description) { }