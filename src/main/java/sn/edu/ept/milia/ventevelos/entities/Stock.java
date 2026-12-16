package sn.edu.ept.milia.ventevelos.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "stock")
public class Stock {

    @EmbeddedId
    private StockId id;

    // magasin est dans la base vente (cle etrangere vers vente.magasin)
    @MapsId("magasinId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "MAGASIN_ID")
    private Magasin magasin;

    @MapsId("produitId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PRODUIT_ID")
    private Produit produit;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;
}
