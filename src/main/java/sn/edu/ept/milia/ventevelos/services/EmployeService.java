package sn.edu.ept.milia.ventevelos.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.edu.ept.milia.ventevelos.dto.EmployeDto;
import sn.edu.ept.milia.ventevelos.repositories.EmployeRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class EmployeService {

    private final EmployeRepository employeRepository;

    public List<EmployeDto> getAll() {
        return employeRepository.findAllAvecMagasinEtManager()
                .stream()
                .map(EmployeDto::from)
                .toList();
    }
}
