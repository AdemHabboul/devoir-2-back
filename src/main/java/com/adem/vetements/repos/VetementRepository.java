package com.adem.vetements.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.adem.vetements.entities.Marque;
import com.adem.vetements.entities.Vetement;

public interface VetementRepository extends JpaRepository<Vetement, Long> {
	List<Vetement> findByNomVetement(String nom);
	List<Vetement> findByNomVetementContains(String nom);   
	
	@Query("select v from Vetement v where v.nomVetement like %:nom and v.prixVetement > :prix")
	List<Vetement> findByNomPrix (@Param("nom") String nom,@Param("prix") Double prix);
    
	@Query("select v from Vetement v where v.marque = ?1")
	List<Vetement> findByMarque (Marque marque);
	
	List<Vetement> findByMarqueIdMar(Long id);
	
	List<Vetement> findByOrderByNomVetementAsc();
	
	@Query("select v from Vetement v order by v.nomVetement ASC, v.prixVetement DESC")
	List<Vetement> trierVetementsNomsPrix ();
	              

}
