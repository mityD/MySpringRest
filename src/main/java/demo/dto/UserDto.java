package demo.dto;

import demo.entity.Role;
import demo.entity.User;

import java.util.Set;
import java.util.stream.Collectors;

public class UserDto {

    private Long id;
    private String firstName;
    private String lastName;
    private Long age;
    private String email;
    private Set<String> roles;

    public UserDto(User user) {
        this.id = user.getId();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.age = user.getAge();
        this.email = user.getEmail();
        this.roles = user.getRoles().stream()
                .map(Role::getRolename)
                .map(r -> r.replace("ROLE_", ""))
                .collect(Collectors.toSet());
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Long getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public Set<String> getRoles() {
        return roles;
    }
}
