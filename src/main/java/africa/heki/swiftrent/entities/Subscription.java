package africa.heki.swiftrent.entities;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSubscription;
    private String plan;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    @ManyToOne()
    @JoinColumn(name = "memberId")
    private Member subscriber;

    private String createdBy;
    private String modifiedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
