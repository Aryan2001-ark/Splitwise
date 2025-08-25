package Splitwise.impl.Backend.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import java.util.List;

@Data
public class GroupRequest {
    @NotBlank
    private String name;

    @NotEmpty
    private List<String> memberIds;
}
