package sn.edu.ept.milia.ventevelos.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "article_commande", catalog = "vente")
public class ArticleCommande {

    @EmbeddedId
    private ArticleCommandeId id;

    @MapsId("numeroCommande")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "NUMERO_COMMANDE")
    private Commande commande;

    // produit est dans la base production
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PRODUIT_ID", nullable = false)
    private Produit produit;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;

    @Column(name = "PRIX_DEPART", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixDepart;

    @Column(name = "REMISE", nullable = false, precision = 10, scale = 2)
    private BigDecimal remise;
}
