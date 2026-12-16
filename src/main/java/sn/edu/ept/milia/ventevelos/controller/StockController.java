package sn.edu.ept.milia.ventevelos.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.edu.ept.milia.ventevelos.dto.StockMagasinDto;
import sn.edu.ept.milia.ventevelos.dto.StockProduitDto;
import sn.edu.ept.milia.ventevelos.services.ProduitService;
import sn.edu.ept.milia.ventevelos.services.StockService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/stocks")
public class StockController {

    private final StockService stockService;
    private final ProduitService produitService;

    @Operation(summary = "Stock restant par produit", description = "Somme des quantités de tous les magasins")
    @GetMapping
    public List<StockProduitDto> stockRestantParProduit() {
        return stockService.stockRestantParProduit();
    }

    @Operation(summary = "Détail du stock d'un produit", description = "Quantité disponible dans chaque magasin")
    @GetMapping("/produits/{id}")
    public ResponseEntity<List<StockMagasinDto>> stockParMagasin(@PathVariable Integer id) {
        if (!produitService.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(stockService.stockParMagasin(id));
    }
}
