package Splitwise.impl.Backend.dto;


import lombok.Data;

import java.util.List;

@Data
public class ExpenseRequest {
    private String description;
    private Double amount;
    private String paidByUserId;
    private String groupId;                // optional
    private List<String> participantUserIds;
}

