package africa.heki.swiftrent.v1.services;

import africa.heki.swiftrent.entities.Property;
import com.fasterxml.jackson.databind.annotation.JsonAppend;

import java.util.List;
import java.util.UUID;

public interface PropertyService {
    Property saveProporty(Property property);
    Property updateProporty(Property property);
    Void deleteProporty(Property property);

    List<Property> findByName(String name);
    Property findById(UUID id);
    Property findPropertyById(UUID id);

}
