package sn.edu.ept.milia.ventevelos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sn.edu.ept.milia.ventevelos.entities.Employe;

import java.util.List;

public interface EmployeRepository extends JpaRepository<Employe, Integer> {

    // join fetch : on charge magasin et manager en une seule requete
    @Query("SELECT e FROM Employe e JOIN FETCH e.magasin LEFT JOIN FETCH e.manager ORDER BY e.id")
    List<Employe> findAllAvecMagasinEtManager();
}
