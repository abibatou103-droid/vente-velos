package sn.edu.ept.milia.ventevelos.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

/**
 * Adresse partagee par Magasin et Client (@Embedded).
 * Les colonnes restent dans la table de l'entite qui l'utilise.
 */
@Getter
@Setter
@Embeddable
public class Adresse {

    @Column(name = "ADRESSE")
    private String rue;

    @Column(name = "VILLE")
    private String ville;

    @Column(name = "ETAT", length = 25)
    private String etat;

    @Column(name = "CODE_ZIP", length = 5)
    private String codeZip;
}
