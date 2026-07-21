package africa.heki.swiftrent.v1.services;

import africa.heki.swiftrent.entities.Categorie;
import africa.heki.swiftrent.entities.Produit;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProduitService {
    Produit saveProduit(Produit p);
    Produit updateProduit(Produit p);
    void deleteProduit(Produit p);
    void deleteProduitById(Long id);
    Produit getProduit(Long id);

    Produit getProduitById(Long id);

    List<Produit> getAllProduits();
    List<Produit> findByNomPrix(String nom, Double prix);
    List<Produit> findByCategorie(Categorie cat);
    List<Produit> findByCategorieIdCat(Long id);
    List<Produit> findByOrderByNomProduitAsc();
    List<Produit> trirProduitsNomsPrix();
}


