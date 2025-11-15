package org.example.crud;

import java.util.Objects;
import java.util.UUID;

public final class UserRecord {
    private final UUID id;
    private final String name;
    private final String email;
    private final Integer age; // nullable

    public UserRecord(UUID id, String name, String email, Integer age) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = Objects.requireNonNull(name, "name");
        this.email = Objects.requireNonNull(email, "email");
        this.age = age;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; }

    public UserRecord withName(String newName) {
        return new UserRecord(this.id, newName, this.email, this.age);
    }

    public UserRecord withEmail(String newEmail) {
        return new UserRecord(this.id, this.name, newEmail, this.age);
    }

    public UserRecord withAge(Integer newAge) {
        return new UserRecord(this.id, this.name, this.email, newAge);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserRecord)) return false;
        UserRecord that = (UserRecord) o;
        return id.equals(that.id)
                && name.equals(that.name)
                && email.equals(that.email)
                && Objects.equals(age, that.age);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email, age);
    }

    @Override
    public String toString() {
        return "UserRecord{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                '}';
    }
}
