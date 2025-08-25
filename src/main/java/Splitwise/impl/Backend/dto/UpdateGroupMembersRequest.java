package Splitwise.impl.Backend.dto;

import lombok.Data;

import java.util.List;

@Data
public class UpdateGroupMembersRequest {
    private List<String> memberIds;
}

