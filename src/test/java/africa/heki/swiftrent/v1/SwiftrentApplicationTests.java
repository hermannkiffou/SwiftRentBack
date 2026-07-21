package africa.heki.swiftrent.v1;


import africa.heki.swiftrent.entities.Categorie;
import africa.heki.swiftrent.entities.Member;
import africa.heki.swiftrent.entities.Produit;
import africa.heki.swiftrent.repos.ProduitRepository;
import africa.heki.swiftrent.repos.MemberRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.List;

@SpringBootTest
class SwiftrentApplicationTests {

	@Autowired
	private ProduitRepository produitRepository;

	@Test
	public void testCreateProduit() {
		Produit prod = new Produit("Patte Dentifrice Longrich", 4500.500, new Date());
		produitRepository.save(prod);
	}

	@Test
	public void testFindProduit()
	{
		Produit p = produitRepository.findById(2L).get();
		System.out.println(p);
	}

	@Test
	public void testUpdateProduit()
	{
		Produit p = produitRepository.findById(1L).get();
		p.setPrixProduit(45000000.0);
		p.setNomProduit("Appartement 3 pièces");
		produitRepository.save(p);
	}

	@Test
	public void testDeleteProduit()
	{
		produitRepository.deleteById(1L);;
	}

	@Test
	public void testListerTousProduits()
	{
		List<Produit> prods = produitRepository.findAll();
		for (Produit p : prods)
		{
			System.out.println(p);
		}
	}

	@Test
	public void testFindByNomProduit(){
		List<Produit> prods = produitRepository.findByNomProduit("Hyundai Tucson");
		for (Produit p : prods){
			System.out.println(p);
		}
	}

	@Test
	public void testFindByNomProduitContains()
	{
		List<Produit> prods = produitRepository.findByNomProduitContains("Ma");
		for (Produit p : prods){
			System.out.println(p);
		}
	}

	@Test
	public void testfindByNomPrix(){
		List<Produit> prods = produitRepository.findByNomPrix("Pro",85000.0);
		for(Produit p : prods)
			{
			System.out.println(p);
			}
	}

	@Test
	public void testfindByCategorie(){
		Categorie cat = new Categorie();
		cat.setIdCat(7L);
		List<Produit> prods = produitRepository.findByCategorie(cat);
		for(Produit p : prods)
			{
			System.out.println(p);
			}
	}

	@Test
	public void findByCategorieIdCat(){
		List<Produit> prods = produitRepository.findByCategorieIdCat(10L);
		for(Produit p : prods)
			{
			System.out.println(p);
			}
	}

	@Test
	public void testfindByOrderByNomProduitAsc()
	{
		List<Produit> prods = produitRepository.findByOrderByNomProduitAsc();
		for(Produit p : prods)
			{
			System.out.println(p);
			}
	}

	@Test
	public void testtrirProduitsNomsPrix()
	{
		List<Produit> prods = produitRepository.trirProduitsNomsPrix();
		for(Produit p : prods)
			{
			System.out.println(p);
			}
	}


	@Autowired
	MemberRepository memberRepository;

	@Test
	public void createUserTest(){
		Member member = new Member();
		member.setFirstName("Kiff");
		member.setLastName("Mister");
		member.setEmail("misterkiff@gmail.com");
		member.setPassword("1234");
		member.setPhoneNumber("1234567890");
		member.setCreatedDate(new Date());
		member.setIsConnecte(false);
		member.setIsAdmin(true);
		member.setIsEmailVerified(false);
		member.setIsPhoneVerified(false);

		memberRepository.save(member);
	}

	@Test
    void findAllMembersTest(){
		List<Member> members = memberRepository.findAll();
		for(Member m : members){
			System.out.println(m);
		}

	}

}
