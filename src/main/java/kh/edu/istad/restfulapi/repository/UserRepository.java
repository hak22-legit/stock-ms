package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface UserRepository extends JpaRepository <User, UUID> {

    // Native SQL Query vs JPQL
    @Query(
//            value = """
//                SELECT EXISTS(
//                    SELECT *
//                    FROM users
//                    WHERE id = ?1
//            );
//            """,
//            nativeQuery = true
            value = """
                SELECT EXISTS(
                    SELECT u.id, u.username
                    FROM User AS u
                    WHERE u.username = ?1
            )
            """,
            nativeQuery = false
    )
    boolean checkUsername(String username);

    /**
     * SELECT EXISTS(
     *      SELECT *
     *      FROM users
     *      WHERE id = '................................'
     * );
     * */


    List<User> id(UUID id);

    boolean existsByUsername(String username);

    // Expected result -> Single -> Optional<SingleObject>
    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);

    // Expected result -> List
    List<User> findByIsActive(Boolean isActive);
}





