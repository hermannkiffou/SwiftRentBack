package africa.heki.swiftrent.v1.controllers;
import africa.heki.swiftrent.entities.Produit;
import africa.heki.swiftrent.v1.services.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProduitController {

    @Autowired
    ProduitService produitService;

    @GetMapping()
    public List<Produit> getAllProduits(){
        return produitService.getAllProduits();
    }

    @GetMapping("/{id}")
    public Produit getProduitById(@PathVariable Long id){
        return produitService.getProduit(id);
    }

    @PostMapping()
    public Produit createProduit(@RequestBody Produit p){
        return produitService.saveProduit(p);
    }

    @PutMapping()
    public Produit updateProduit(@RequestBody Produit produit){
        return produitService.updateProduit(produit);
    }

    @DeleteMapping("/{id}")
    public void deleteProduit(@PathVariable("id") Long id){
        produitService.deleteProduitById(id);
    }

    @GetMapping("/prodscat/{idCat}")
    public List<Produit> getProduitByCatId(@PathVariable("idCat") Long idCat){
        return produitService.findByCategorieIdCat(idCat);
    }
}
