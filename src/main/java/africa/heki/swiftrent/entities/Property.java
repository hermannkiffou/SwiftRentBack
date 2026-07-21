package africa.heki.swiftrent.entities;

import africa.heki.swiftrent.enums.Currency;
import africa.heki.swiftrent.enums.PropertyType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String title;
    private String description;
    private int price;
    private String number;
    private String whatappNumber;

    private String latitude;
    private String longitude;
    private String address;
    private String city;
    private String municipality; //Commune , districte
    private String country;

    @Enumerated(EnumType.STRING)
    private PropertyType type;//type d'appartement(Studio, Pentouse, Villa Basse, duplexe, Magasin...

    @Enumerated(EnumType.STRING)
    private Currency currency;

    private Boolean isAvailable;
    private Boolean forRent;
    private Boolean forSell;
    private Boolean isSelled;
    private Boolean isFinished;

    private LocalDateTime availablefrom;
    private LocalDateTime sellfrom;
    private LocalDateTime rentedAt;
    private LocalDateTime availableto;

    private LocalDateTime selledAt; //Vendu le
    private LocalDateTime finishAt;

    @ManyToOne
    @JoinColumn(name="ownerId", nullable=true)
    private Member owner;//Propriétaire

    @ManyToOne
    @JoinColumn(name="tenantId",nullable=true)
    private Member tenant;//Locataire

    @JsonIgnore
    @OneToMany(mappedBy = "sale")
    @ToString.Exclude
    private List<Sale> sales;  //Les differente vente liées à la propriété.

    @JsonIgnore
    @OneToMany(mappedBy = "tenancy")
    @ToString.Exclude
    private List<Tenancy> tenancies;//Les Locations liées à cette propriété.

    private String createdBy;
    private String modifiedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /*@ManyToOne
    @JoinColumn(name = "propertyId")
    private Member property;

    @ManyToOne
    @JoinColumn(name = "propertyId")
    private Member member; */

}
