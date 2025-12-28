package org.telusko.fooddeliveryproject.repository;
;
import org.springframework.data.jpa.repository.JpaRepository;
import org.telusko.fooddeliveryproject.model.User;

import java.util.Optional;
public interface UserRepository extends JpaRepository<User, String> {


    //email: return the optional of user
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);


}
