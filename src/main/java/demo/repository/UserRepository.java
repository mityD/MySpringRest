package demo.repository;


import demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByFirstName(String firstName);

    @Query("SELECT u FROM User u LEFT JOIN FETCH u.roles WHERE u.firstName = :firstName")
    Optional<User> findByFirstNameWithRoles(@Param("firstName") String firstName);
}
