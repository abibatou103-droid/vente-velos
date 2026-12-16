package sn.edu.ept.milia.ventevelos.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.edu.ept.milia.ventevelos.dto.ProduitDto;
import sn.edu.ept.milia.ventevelos.repositories.ProduitRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class ProduitService {

    private final ProduitRepository produitRepository;

    public List<ProduitDto> getAll() {
        return produitRepository.findAllAvecMarqueEtCategorie()
                .stream()
                .map(ProduitDto::from)
                .toList();
    }

    public boolean existe(Integer id) {
        return produitRepository.existsById(id);
    }
}
