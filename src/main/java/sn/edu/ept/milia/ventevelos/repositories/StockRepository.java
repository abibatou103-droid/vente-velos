package sn.edu.ept.milia.ventevelos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sn.edu.ept.milia.ventevelos.dto.StockMagasinDto;
import sn.edu.ept.milia.ventevelos.dto.StockProduitDto;
import sn.edu.ept.milia.ventevelos.entities.Stock;
import sn.edu.ept.milia.ventevelos.entities.StockId;

import java.util.List;

public interface StockRepository extends JpaRepository<Stock, StockId> {

    // LEFT JOIN : un produit absent de la table stock apparait avec 0
    @Query("""
            SELECT new sn.edu.ept.milia.ventevelos.dto.StockProduitDto(p.id, p.nom, COALESCE(SUM(s.quantite), 0L))
            FROM Produit p LEFT JOIN Stock s ON s.produit = p
            GROUP BY p.id, p.nom
            ORDER BY p.id
            """)
    List<StockProduitDto> stockRestantParProduit();

    @Query("""
            SELECT new sn.edu.ept.milia.ventevelos.dto.StockMagasinDto(m.id, m.nom, s.quantite)
            FROM Stock s JOIN s.magasin m
            WHERE s.produit.id = :produitId
            ORDER BY m.id
            """)
    List<StockMagasinDto> stockParMagasin(@Param("produitId") Integer produitId);
}
