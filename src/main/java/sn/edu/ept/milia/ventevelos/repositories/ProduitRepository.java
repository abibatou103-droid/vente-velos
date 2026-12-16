package sn.edu.ept.milia.ventevelos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sn.edu.ept.milia.ventevelos.entities.Produit;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {

    @Query("SELECT p FROM Produit p JOIN FETCH p.marque JOIN FETCH p.categorie ORDER BY p.id")
    List<Produit> findAllAvecMarqueEtCategorie();
}
