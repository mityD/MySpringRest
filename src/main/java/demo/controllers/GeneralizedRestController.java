package demo.controllers;


import demo.dto.UserDto;
import demo.entity.User;
import demo.services.RoleService;
import demo.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController()
@RequestMapping("/api")
public class GeneralizedRestController {

    private final UserService userService;
    private final RoleService roleService;

    public GeneralizedRestController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveUser(String firstName, String lastName, Long age, String email,
                                      String password, Set<Long> roleId) {
        userService.save(firstName, lastName, age, email, password, roleId);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/admin")
    public ResponseEntity<List<UserDto>> getUsersForApi() {
        List<UserDto> users = userService.findAll().stream()
                .map(UserDto::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    @GetMapping("/user")
    public ResponseEntity<UserDto> getUsedId(Authentication authentication) {;
        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(new UserDto(user));
    }

    @PutMapping("/edit")
    public ResponseEntity<?> updateUser(Long id, String firstName, String lastName, Long age, String email,
                                        String password, Set<Long> roleIds) {
        userService.update(id, firstName, lastName, age, email, password, roleIds);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteUser(Long id) {
        userService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
