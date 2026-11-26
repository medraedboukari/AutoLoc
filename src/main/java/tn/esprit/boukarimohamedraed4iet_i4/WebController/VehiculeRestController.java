package tn.esprit.boukarimohamedraed4iet_i4.WebController;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.CategorieVehicule;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.Vehicule;
import tn.esprit.boukarimohamedraed4iet_i4.Services.IVehiculeServices;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.VehiculeDTO;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;
@Tag(name="Vehicule Management", description="Gestion: vehicule")
@RestController
@RequestMapping("vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {
    private final IVehiculeServices iVehiculeServices;

    @PostMapping("add")
    public VehiculeDTO create(@RequestBody Vehicule vehicule) {
        return VehiculeMapper.toDto(iVehiculeServices.add(vehicule));
    }

    @GetMapping("get/{id}")
    public VehiculeDTO getById(@PathVariable long id) {
        return VehiculeMapper.toDto(iVehiculeServices.getById(id));
    }

    @PutMapping("update")
    public VehiculeDTO update(@RequestBody Vehicule vehicule) {
        return VehiculeMapper.toDto(iVehiculeServices.update(vehicule));
    }

    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable long id) {
        iVehiculeServices.deleteById(id);
    }

    @GetMapping("all")
    public List<VehiculeDTO> findAll() {
        return iVehiculeServices.findAll().stream()
                .map(VehiculeMapper::toDto)
                .toList();
    }

    @GetMapping("bycategory/{categorie}")
    public List<VehiculeDTO> findByCategorie(@PathVariable CategorieVehicule categorie) {
        return iVehiculeServices.getAllByCategorie(categorie).stream()
                .map(VehiculeMapper::toDto)
                .toList();
    }

    @GetMapping("bycategory/{categorie}/tarif")
    public List<VehiculeDTO> findByCategorieAndTarifJournalier(
            @PathVariable CategorieVehicule categorie,
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max
    ) {
        return iVehiculeServices.getAllByCategorieAndTarifJournalierBetween(categorie, min, max).stream()
                .map(VehiculeMapper::toDto)
                .toList();
    }

    @PutMapping("assign/{vehiculeId}/to/{agenceId}")
    public VehiculeDTO assignToAgence(@PathVariable Long vehiculeId, @PathVariable Long agenceId) {
        return VehiculeMapper.toDto(iVehiculeServices.assignToAgence(vehiculeId, agenceId));
    }

    @PutMapping("unassign/{vehiculeId}/from/agence")
    public VehiculeDTO unassignFromAgence(@PathVariable Long vehiculeId) {
        return VehiculeMapper.toDto(iVehiculeServices.unassignFromAgence(vehiculeId));
    }

    @PutMapping("assign/{vehiculeId}/to/equipement/{equipementId}")
    public VehiculeDTO assignToEquipement(@PathVariable Long vehiculeId, @PathVariable Long equipementId) {
        return VehiculeMapper.toDto(iVehiculeServices.assignToEquipement(vehiculeId, equipementId));
    }

    @ExceptionHandler(EntityNotFoundException.class)
    @org.springframework.web.bind.annotation.ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(EntityNotFoundException exception) {
        return exception.getMessage();
    }

    @PutMapping("unassign/{vehiculeId}/from/equipement/{equipementId}")
    public VehiculeDTO unassignFromEquipement(@PathVariable Long vehiculeId, @PathVariable Long equipementId) {
        return VehiculeMapper.toDto(iVehiculeServices.unassignFromEquipement(vehiculeId, equipementId));
    }


}
