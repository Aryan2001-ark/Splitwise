package Splitwise.impl.Backend.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "balances")
public class Balance {

    @Id
    private String id;

    private String fromUserId;  // user who owes
    private String toUserId;    // user who should be paid
    private double amount;      // amount owed
}

