package demo.dataRole;

import demo.entity.Role;
import demo.entity.User;
import demo.repository.RoleRepository;
import demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== DATA INITIALIZER ===");

        Role userRole = roleRepository.findByRolename("ROLE_USER").orElse(null);
        if (userRole == null) {
            userRole = new Role("ROLE_USER");
            roleRepository.save(userRole);
            System.out.println("Created ROLE_USER");
        }

        Role adminRole = roleRepository.findByRolename("ROLE_ADMIN").orElse(null);
        if (adminRole == null) {
            adminRole = new Role("ROLE_ADMIN");
            roleRepository.save(adminRole);
            System.out.println("Created ROLE_ADMIN");
        }

        if (userRepository.findByFirstName("admin").isEmpty()) {
            User admin = new User();
            admin.setFirstName("admin");
            admin.setLastName("admin");
            admin.setAge(33L);
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setEmail("admin@example.com");
            admin.setRoles(Set.of(adminRole, userRole));
            userRepository.save(admin);
            System.out.println("Created admin user with password 'admin'");
        }

        if (userRepository.findByFirstName("user").isEmpty()) {
            User user = new User();
            user.setFirstName("user");
            user.setLastName("user");
            user.setAge(22L);
            user.setPassword(passwordEncoder.encode("user"));
            user.setEmail("user@example.com");
            user.setRoles(Set.of(userRole));
            userRepository.save(user);
            System.out.println("Created regular user with password 'user'");
        }

        System.out.println("=== DATA INITIALIZER END ===");
    }


}
