package sn.edu.ept.milia.ventevelos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.ept.milia.ventevelos.entities.Client;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Integer> {

    // recherche sur un champ de l'objet embarque Adresse
    List<Client> findByAdresseVilleIgnoreCase(String ville);
}
