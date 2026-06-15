package demo.controllers;

import demo.dto.UserDto;
import demo.entity.User;
import demo.services.RoleService;
import demo.services.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller()
public class AdminController {

    private final UserService userService;
    private final RoleService roleService;
    private final GeneralizedRestController generalizedRestController;

    public AdminController(UserService userService, RoleService roleService,
                           GeneralizedRestController generalizedRestController) {
        this.userService = userService;
        this.roleService = roleService;
        this.generalizedRestController = generalizedRestController;
    }

    @GetMapping("/admin")
    public String adminPage(Authentication authentication, Model model) {
        User user = (User) authentication.getPrincipal();
        model.addAttribute("user", user);
        model.addAttribute("users", userService.findAll());
        model.addAttribute("allRoles", roleService.findAllRoles());
        model.addAttribute("newUser", new User());
        return "admin";
    }

    @PostMapping("/save")
    public String saveUser(@RequestParam(value = "firstName") String firstName,
                           @RequestParam(value = "lastName") String lastName,
                           @RequestParam(value = "age") Long age,
                           @RequestParam(value = "email") String email,
                           @RequestParam(value = "password") String password,
                           @RequestParam(value = "roles", required = false) Set<Long> roleId) {
        generalizedRestController.saveUser(firstName, lastName, age, email, password, roleId);
        return "redirect:/admin";
    }

    @PostMapping("/edit")
    public String editUser(@RequestParam(value = "id") Long id,
                           @RequestParam(value = "firstName") String firstName,
                           @RequestParam(value = "lastName") String lastName,
                           @RequestParam(value = "age") Long age,
                           @RequestParam(value = "email") String email,
                           @RequestParam(value = "password", required = false) String password,
                           @RequestParam(value = "roles", required = false) Set<Long> roleIds) {
        generalizedRestController.updateUser(id, firstName, lastName, age, email, password, roleIds);
        return "redirect:/admin";
    }

    @GetMapping("/delete")
    public String deleteUser(@RequestParam("id") Long id) {
        generalizedRestController.deleteUser(id);
        return "redirect:/admin";
    }
}
