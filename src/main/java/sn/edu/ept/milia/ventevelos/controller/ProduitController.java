package sn.edu.ept.milia.ventevelos.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.edu.ept.milia.ventevelos.dto.ProduitDto;
import sn.edu.ept.milia.ventevelos.services.ProduitService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/produits")
public class ProduitController {

    private final ProduitService produitService;

    @Operation(summary = "Liste des produits", description = "Avec la marque et la catégorie de chaque produit")
    @GetMapping
    public List<ProduitDto> getAll() {
        return produitService.getAll();
    }
}
