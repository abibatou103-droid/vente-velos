package sn.edu.ept.milia.ventevelos.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.edu.ept.milia.ventevelos.dto.EmployeDto;
import sn.edu.ept.milia.ventevelos.services.EmployeService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/employes")
public class EmployeController {

    private final EmployeService employeService;

    @Operation(summary = "Liste des employés", description = "Avec le magasin et le manager de chaque employé")
    @GetMapping
    public List<EmployeDto> getAll() {
        return employeService.getAll();
    }
}
