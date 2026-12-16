package sn.edu.ept.milia.ventevelos.dto;

import sn.edu.ept.milia.ventevelos.entities.Produit;

import java.math.BigDecimal;

public record ProduitDto(
        Integer id,
        String nom,
        String marque,
        String categorie,
        Short anneeModel,
        BigDecimal prixDepart
) {
    public static ProduitDto from(Produit p) {
        return new ProduitDto(
                p.getId(),
                p.getNom(),
                p.getMarque().getNom(),
                p.getCategorie().getNom(),
                p.getAnneeModel(),
                p.getPrixDepart()
        );
    }
}
