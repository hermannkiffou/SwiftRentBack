package africa.heki.swiftrent.entities;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Video {
    @Id
    @UuidGenerator
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String description;
    private String title;
    private String thumbnail;// Image d'accroche

    @ManyToOne
    private Property property;

    private String createdBy;
    private String modifiedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
