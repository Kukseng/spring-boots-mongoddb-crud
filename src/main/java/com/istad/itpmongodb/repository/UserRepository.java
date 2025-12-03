package com.istad.itpmongodb.repository;



import com.istad.itpmongodb.domain.User;
import com.istad.itpmongodb.filter.FilterableRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.List;

public interface UserRepository extends MongoRepository<User, String>, FilterableRepository<User> {

    @Query("{name: { $regex: ?0, $options: 'i' }}")
    List<User> findByName(String name);

    @Query("{name: {$regex: ?0, $option: 'i'}}")
    List<User> filterByName(String name);

    @Query("{ 'city' : ?0, 'age' : { $lt : ?1 } }")  
    List<User> filter(String city, Integer age);
}
