package sn.edu.ept.milia.ventevelos.dto;

import sn.edu.ept.milia.ventevelos.entities.Employe;

public record EmployeDto(
        Integer id,
        String prenom,
        String nom,
        String email,
        String telephone,
        boolean actif,
        String magasin,
        String manager
) {
    public static EmployeDto from(Employe e) {
        return new EmployeDto(
                e.getId(),
                e.getPrenom(),
                e.getNom(),
                e.getEmail(),
                e.getTelephone(),
                Boolean.TRUE.equals(e.getActif()),
                e.getMagasin().getNom(),
                e.getManager() == null ? null : e.getManager().getNomComplet()
        );
    }
}
