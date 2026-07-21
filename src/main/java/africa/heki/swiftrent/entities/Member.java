package africa.heki.swiftrent.entities;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String password;
    private Double balance;//La balance du propriétaire pour voir Combien il faut pour le reversement.
    private Boolean isEmailVerified;
    private Boolean isPhoneVerified;
    private Boolean isPhoneWhatsApp;
    private Boolean isActive;
    private Boolean isAdmin;
    private Date dateOfBirth;
    private Boolean isConnecte;
    private Boolean isUpdate;
    private Date createdDate;
    private Long createdUser;
    private Date modifiedDate;
    private Long modifiedUser;
    private Date lastLoginDate;
    private String profilPicture;

    private Double area; //Superficie
    private Integer floor; //Etage
    private Integer currency; //Dévise

    private Integer rooms; // Nombre total de pièces
    private Integer bedrooms;  // Nombre de chambres
    private Integer bathrooms; //Nombre des salle de bain
    private Integer livingRooms;//propertyIdNombre de Salons

    @JsonIgnore
    @OneToMany(mappedBy = "owner")
    private List<Property> properties;

    @JsonIgnore
    @OneToMany(mappedBy = "subscriber")
    private List<Subscription> subscriptions;

    @JsonIgnore
    @OneToMany(mappedBy = "tenant")
    private List<Tenancy> tenancies;

    private String createdBy;
    private String modifiedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
