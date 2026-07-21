package africa.heki.swiftrent.entities;

import africa.heki.swiftrent.enums.Currency;
import africa.heki.swiftrent.enums.SaleStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private Double totalPrice;
    private Double advancePayment;
    private Double remainingBalance;

    @Enumerated(EnumType.STRING)
    private Currency currency;

    @Enumerated(EnumType.STRING)
    private SaleStatus saleStatus;

    @ManyToOne
    @JoinColumn(name = "sale_id")
    private Property sale;

   /* @ManyToOne
    private Member seller;

    @ManyToOne
    private Member buyer;



    @OneToMany(mappedBy = "payment")
    List<Payment> payments; */



    private String createdBy;
    private String modifiedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
