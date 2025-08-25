package Splitwise.impl.Backend.entity;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.UUID;

@Document(collection = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @Builder.Default
    private String id= UUID.randomUUID().toString();

    private String name;
    private String email;
    private String phone;

    @Builder.Default
    private Instant createdAt = Instant.now();
}
