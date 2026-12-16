package sn.edu.ept.milia.ventevelos.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "commande", catalog = "vente")
public class Commande {

    @Id
    @Column(name = "NUMERO")
    private Integer numero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CLIENT_ID")
    private Client client;

    @Column(name = "STATUT", nullable = false)
    private Short statut;

    @Column(name = "DATE_COMMANDE", nullable = false)
    private LocalDate dateCommande;

    @Column(name = "DATE_LIVRAISON_VOULUE", nullable = false)
    private LocalDate dateLivraisonVoulue;

    @Column(name = "DATE_LIVRAISON")
    private LocalDate dateLivraison;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "VENDEUR_ID", nullable = false)
    private Employe vendeur;

    @OneToMany(mappedBy = "commande")
    private List<ArticleCommande> articles = new ArrayList<>();
}
