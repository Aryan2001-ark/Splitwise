package Splitwise.impl.Backend.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "expenses")
public class Expense {

    @Id
    private String id = UUID.randomUUID().toString();

    private String description;
    private double amount;
    private String paidByUserId;
    private List<String> participantUserIds;
    private String groupId;             // optional: groupId if tagged to a group
}
