package org.example.repository;
import java.util.List;
import java.util.Optional;

import org.example.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.repository.Query;


@Repository
public interface UserRepository extends MongoRepository<User,String> {

    @Query("{ 'email' : ?0 }")
    Optional<User> findByEmail(String email);

    @Query("{ 'id' : ?0 }")
    Optional<User> getReferenceById(String id);

    boolean existsByEmail(String email);

    
    
}
