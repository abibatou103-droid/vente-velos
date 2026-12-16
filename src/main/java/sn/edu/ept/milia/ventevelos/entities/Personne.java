package sn.edu.ept.milia.ventevelos.entities;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

/**
 * Champs communs a Employe et Client.
 * @MappedSuperclass : pas de table PERSONNE, les colonnes restent
 * dans les tables employe et client (structure de la base inchangee).
 */
@Getter
@Setter
@MappedSuperclass
public abstract class Personne {

    @Column(name = "PRENOM", nullable = false)
    private String prenom;

    @Column(name = "NOM", nullable = false)
    private String nom;

    @Column(name = "EMAIL", nullable = false)
    private String email;

    @Column(name = "TELEPHONE", length = 25)
    private String telephone;

    public String getNomComplet() {
        return prenom + " " + nom;
    }
}
