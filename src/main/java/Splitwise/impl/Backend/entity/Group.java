package Splitwise.impl.Backend.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Document(collection = "groups")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Group {
    @Id
    @Builder.Default
    private String id = UUID.randomUUID().toString();

    private String name;
    private List<String> memberIds; // List of User IDs who are members of the group

    @Builder.Default
    private Instant createdAt = Instant.now();
}

