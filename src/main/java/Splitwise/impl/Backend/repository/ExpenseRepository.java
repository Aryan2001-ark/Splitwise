package Splitwise.impl.Backend.repository;


import Splitwise.impl.Backend.entity.Expense;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ExpenseRepository extends MongoRepository<Expense, String> {
    // Custom finder: get all expenses involving a specific user
    List<Expense> findByParticipantUserIdsContaining(String userId);

    // (Optional) get all expenses for a group
    List<Expense> findByGroupId(String groupId);
}


