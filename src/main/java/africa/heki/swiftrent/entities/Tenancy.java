package africa.heki.swiftrent.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Tenancy {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String Description;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Member tenant;

    @ManyToOne
    @JoinColumn(name = "Tenancy_id")
    private Property tenancy;

   /* @JsonIgnore
    @OneToMany(mappedBy = "payment")
    List<Payment> payments; */


    private LocalDate startDate;
    private LocalDate endDate;

    private String createdBy;
    private String modifiedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


}
