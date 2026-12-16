package sn.edu.ept.milia.ventevelos.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.edu.ept.milia.ventevelos.entities.Magasin;
import sn.edu.ept.milia.ventevelos.repositories.MagasinRepository;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/magasins")
public class MagasinController {

    private final MagasinRepository magasinRepository;

    @Operation(summary = "Liste des magasins", description = "L'adresse est un objet @Embedded")
    @GetMapping
    public List<Magasin> getAll() {
        return magasinRepository.findAll();
    }
}
