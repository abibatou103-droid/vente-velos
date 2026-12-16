package sn.edu.ept.milia.ventevelos.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

/** Cle primaire composee de la table stock (MAGASIN_ID, PRODUIT_ID). */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class StockId implements Serializable {

    @Column(name = "MAGASIN_ID")
    private Integer magasinId;

    @Column(name = "PRODUIT_ID")
    private Integer produitId;
}
