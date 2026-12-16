package sn.edu.ept.milia.ventevelos.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

/** Cle primaire composee de article_commande (NUMERO_COMMANDE, LIGNE). */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class ArticleCommandeId implements Serializable {

    @Column(name = "NUMERO_COMMANDE")
    private Integer numeroCommande;

    @Column(name = "LIGNE")
    private Integer ligne;
}
