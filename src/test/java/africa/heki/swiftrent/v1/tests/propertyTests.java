package africa.heki.swiftrent.v1.tests;

import africa.heki.swiftrent.entities.Property;
import africa.heki.swiftrent.enums.Currency;
import africa.heki.swiftrent.enums.PropertyType;
import africa.heki.swiftrent.repos.PropertyRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.UUID;

import static java.lang.System.*;

@SpringBootTest
public class propertyTests {

    @Autowired
    private PropertyRepository propertyRepository;

    @Test
    public void savePropertyTest(){
        Property property = new Property();
        property.setCountry("Côte d'Ivoire");
        property.setAddress("Rue KASSI BOUAME");
        property.setDescription("Terrain de 250 M2");
        property.setForRent(false);
        property.setForSell(true);
        property.setIsAvailable(true);
        property.setMunicipality("District d'Abidjane");
        property.setNumber("+2250102010200");
        property.setPrice(450000000);
        property.setType(PropertyType.valueOf("LAND"));
        property.setCurrency(Currency.valueOf("XOF"));
        property.setTenant(null);
        property.setOwner(null);
        propertyRepository.save(property);
    }

   @Test
    void testFindById() {
        UUID id=UUID.fromString("81a7a98f-52cf-4bed-b711-55781469568d");
        Property pro = propertyRepository.findById(id).get();
        if(pro!=null){
            System.out.println(pro);
        }else{
            System.out.println("Aucune correspondance !");
        }

    }

    @Test
    void testFindAllProperty() {
        List<Property> pro = propertyRepository.findAll();
        for (Property prop : pro) {
            System.out.println(prop);
        }
    }

    @Test
    void testUpdateProperty() {
        UUID id=UUID.fromString("81a7a98f-52cf-4bed-b711-55781469568d");
        Property pro = propertyRepository.findById(id).get();
        pro.setTitle("Terrain de 150M² en vente à Abidjan");
        pro.setAddress("Rue KASSI BOUAME");
        pro.setDescription("Terrain de 150M²");
        pro.setMunicipality("District d'Abidjan");
        pro.setNumber("+2250203040405");
        pro.setUpdatedAt(LocalDateTime.now());
        try{
            propertyRepository.save(pro);
            System.out.println("Modification éffectuée avec succès !");
        }catch (Exception e){
            System.out.println("Echec de la modifications. Erreur !"+e.getMessage());
        }
    }

    @Test
    void testDeletePropertyById() {
        UUID uuid =  UUID.fromString("7a6e4aa9-6bea-4c4b-8648-c00350af4783");
        try {
            propertyRepository.deleteById(uuid);
            System.out.println("Properté supprrimée avec succès !");
        }catch (Exception e){
            System.out.println("Echec de la suppression de la propriété.");
            System.out.println("Erreur : "+e.getMessage());
        }
    }

   /*@Test
    void testFindByProperty() {
        Property p= propertyRepository.findBy()
   }*/
}
