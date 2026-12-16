package sn.edu.ept.milia.ventevelos.dto;

/** Stock restant d'un produit, tous magasins confondus. */
public record StockProduitDto(
        Integer produitId,
        String produit,
        Long quantiteRestante
) {
}
