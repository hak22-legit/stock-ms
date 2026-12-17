package kh.edu.istad.stockms.repository;

import kh.edu.istad.stockms.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    // Native SQL Query vs JPQL
    @Query(value = """
                SELECT COUNT(u) > 0
                FROM User AS u
                WHERE u.username = ?1
            """)
    boolean checkUsername(String username);

    /**
     * SELECT EXISTS(
     * SELECT *
     * FROM users
     * WHERE id = '................................'
     * );
     */

    boolean existsByUsername(String username);

    // Expected result -> Single -> Optional<SingleObject>
    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);

    // Expected result -> List
    List<User> findByIsActive(Boolean isActive);
}
