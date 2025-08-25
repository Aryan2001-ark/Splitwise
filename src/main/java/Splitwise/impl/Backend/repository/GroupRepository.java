package Splitwise.impl.Backend.repository;

import Splitwise.impl.Backend.entity.Group;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GroupRepository extends MongoRepository<Group, String> {
}

