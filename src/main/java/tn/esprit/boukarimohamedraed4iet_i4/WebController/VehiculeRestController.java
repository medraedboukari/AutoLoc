package tn.esprit.boukarimohamedraed4iet_i4.WebController;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import tn.esprit.boukarimohamedraed4iet_i4.Domain.StatutVehicule;
import tn.esprit.boukarimohamedraed4iet_i4.Services.IVehiculeServices;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.VehiculeDTO;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.VehiculeMapper;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.VehiculeRequestDTO;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.VehiculeResponseDTO;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.VehiculeResumeDTO;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.NbVehiculesAgenceDTO;

import java.math.BigDecimal;
import java.util.List;
import java.time.LocalDate;
@Tag(name="Vehicule Management", description="Gestion: vehicule")
@RestController
@RequestMapping("vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {
    private final IVehiculeServices iVehiculeServices;

    @GetMapping
    public List<VehiculeResumeDTO> findAllResumes() { return iVehiculeServices.findAllResumes(); }

    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) { return iVehiculeServices.findResponseById(id); }

    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> createFromRequest(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(iVehiculeServices.createFromRequest(dto));
    }

    @GetMapping("/recherche/marque/{marque}") public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) { return iVehiculeServices.findByMarque(marque); }
    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}") public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable CategorieVehicule categorie, @PathVariable StatutVehicule statut) { return iVehiculeServices.findByCategorieAndStatut(categorie, statut); }
    @GetMapping("/recherche/tarif/{min}/{max}") public List<VehiculeResumeDTO> findByTarif(@PathVariable BigDecimal min, @PathVariable BigDecimal max) { return iVehiculeServices.findByTarif(min, max); }
    @GetMapping("/recherche/modele/{motCle}") public List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) { return iVehiculeServices.findByModele(motCle); }
    @GetMapping("/recherche/categories/{categories}") public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) { return iVehiculeServices.findByCategories(categories); }
    @GetMapping("/recherche/immatriculation/{immatriculation}/existe") public boolean immatriculationExiste(@PathVariable String immatriculation) { return iVehiculeServices.immatriculationExiste(immatriculation); }
    @GetMapping("/recherche/statut/{statut}/nombre") public long compterParStatut(@PathVariable StatutVehicule statut) { return iVehiculeServices.compterParStatut(statut); }
    @GetMapping("/recherche/moins-chers") public List<VehiculeResumeDTO> findTroisMoinsChers() { return iVehiculeServices.findTroisMoinsChers(); }
    @GetMapping("/recherche/agence/{agenceId}") public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) { return iVehiculeServices.findByAgence(agenceId); }
    @GetMapping("/recherche/sans-agence") public List<VehiculeResumeDTO> findSansAgence() { return iVehiculeServices.findSansAgence(); }

    @GetMapping("/ville/{ville}") public List<VehiculeResumeDTO> findByVilleAgence(@PathVariable String ville) { return iVehiculeServices.findByVilleAgence(ville); }
    @GetMapping("/equipement/{libelle}") public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) { return iVehiculeServices.findByEquipement(libelle); }
    @GetMapping("/equipements/min/{n}") public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) { return iVehiculeServices.findAvecAuMoinsNEquipements(n); }
    @GetMapping("/client/{clientId}") public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) { return iVehiculeServices.findReservesParClient(clientId); }
    @GetMapping("/jamais-reserves") public List<VehiculeResumeDTO> findJamaisReserves() { return iVehiculeServices.findJamaisReserves(); }
    @GetMapping("/maintenance/{date}") public List<VehiculeResumeDTO> findEnMaintenanceLe(@PathVariable LocalDate date) { return iVehiculeServices.findEnMaintenanceLe(date); }
    @GetMapping("/statistiques/agences") public List<NbVehiculesAgenceDTO> compterParAgence() { return iVehiculeServices.compterParAgence(); }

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

    @PutMapping("unassign/{vehiculeId}/from/equipement/{equipementId}")
    public VehiculeDTO unassignFromEquipement(@PathVariable Long vehiculeId, @PathVariable Long equipementId) {
        return VehiculeMapper.toDto(iVehiculeServices.unassignFromEquipement(vehiculeId, equipementId));
    }


}
