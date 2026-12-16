package sn.edu.ept.milia.ventevelos.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.edu.ept.milia.ventevelos.dto.StockMagasinDto;
import sn.edu.ept.milia.ventevelos.dto.StockProduitDto;
import sn.edu.ept.milia.ventevelos.repositories.StockRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class StockService {

    private final StockRepository stockRepository;

    public List<StockProduitDto> stockRestantParProduit() {
        return stockRepository.stockRestantParProduit();
    }

    public List<StockMagasinDto> stockParMagasin(Integer produitId) {
        return stockRepository.stockParMagasin(produitId);
    }
}
