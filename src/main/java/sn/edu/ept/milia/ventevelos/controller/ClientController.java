package sn.edu.ept.milia.ventevelos.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.ept.milia.ventevelos.entities.Client;
import sn.edu.ept.milia.ventevelos.repositories.ClientRepository;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientRepository clientRepository;

    @Operation(summary = "Un client par son id")
    @GetMapping("/{id}")
    public ResponseEntity<Client> getById(@PathVariable Integer id) {
        return ResponseEntity.of(clientRepository.findById(id));
    }

    @Operation(summary = "Clients d'une ville", description = "Recherche sur le champ ville de l'adresse embarquée")
    @GetMapping
    public List<Client> getByVille(@RequestParam String ville) {
        return clientRepository.findByAdresseVilleIgnoreCase(ville);
    }
}
