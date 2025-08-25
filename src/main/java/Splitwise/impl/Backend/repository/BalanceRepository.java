package Splitwise.impl.Backend.repository;

import Splitwise.impl.Backend.entity.Balance;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface BalanceRepository extends MongoRepository<Balance, String> {

    Optional<Balance> findByFromUserIdAndToUserId(String fromUserId, String toUserId);
}

