package africa.heki.swiftrent.v1.services;

import africa.heki.swiftrent.entities.Property;
import africa.heki.swiftrent.repos.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PropertyServiceImpl {
    @Autowired
    private PropertyRepository propertyRepository;
    
    private Property saveProperty(Property property){
        return propertyRepository.save(property);
    }

    private Property updateProperty(Property property){
        return propertyRepository.save(property);
    }
    void deleteProperty(Property property){
        propertyRepository.delete(property);
    }
    private List<Property> findAll(){
        return propertyRepository.findAll();
    }
    private Property getPropertyById(UUID id){
            return propertyRepository.findById(id).get();
    }
}
