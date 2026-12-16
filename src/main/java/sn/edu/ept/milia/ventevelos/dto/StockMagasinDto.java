package sn.edu.ept.milia.ventevelos.dto;

/** Quantite d'un produit dans un magasin donne. */
public record StockMagasinDto(
        Integer magasinId,
        String magasin,
        Integer quantite
) {
}
