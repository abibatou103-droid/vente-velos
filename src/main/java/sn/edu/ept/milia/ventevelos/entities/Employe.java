package sn.edu.ept.milia.ventevelos.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "employe", catalog = "vente")
public class Employe extends Personne {

    @Id
    @Column(name = "ID")
    private Integer id;

    // TINYINT en base (0 / 1)
    @Column(name = "ACTIF", nullable = false)
    private Boolean actif;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    // un employe peut avoir un manager qui est lui aussi un employe
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MANAGER_ID")
    private Employe manager;
}
