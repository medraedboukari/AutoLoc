package tn.esprit.boukarimohamedraed4iet_i4.Services.Impls;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.Agence;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.CategorieVehicule;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.Equipement;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.Vehicule;
import tn.esprit.boukarimohamedraed4iet_i4.Repository.IAgenceRepository;
import tn.esprit.boukarimohamedraed4iet_i4.Repository.IEquipementRepository;
import tn.esprit.boukarimohamedraed4iet_i4.Repository.IVehiculeRepository;
import tn.esprit.boukarimohamedraed4iet_i4.Services.IVehiculeServices;
import tn.esprit.boukarimohamedraed4iet_i4.Exception.ResourceNotFoundException;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.StatutVehicule;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.*;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;
import java.time.LocalDate;
@Service
@RequiredArgsConstructor
@Slf4j

public class VehiculeServiceImpl implements IVehiculeServices {
    private final IVehiculeRepository iVehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IEquipementRepository iEquipementRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public Vehicule getById(long id) {
        return iVehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable avec l'id : " + id));
    }

    @Override
    public Vehicule add(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule update(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteById(long id) {
        iVehiculeRepository.deleteById(id);

    }

    @Override
    public List<Vehicule> findAll() {
        return iVehiculeRepository.findAll();
    }

    @Override
    @Transactional
    public Vehicule assignToAgence(Long vehiculeId, Long agenceId) {
        Vehicule vehicule = getById(vehiculeId);
        Agence agence = iAgenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable avec l'id : " + agenceId));
        //affectation du vehicule à l'agence
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule unassignFromAgence(Long vehiculeId) {
        Vehicule vehicule = getById(vehiculeId);
        vehicule.setAgence(null);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule assignToEquipement(Long vehiculeId, Long equipementId) {
        Vehicule vehicule = getById(vehiculeId);
        Equipement equipement = iEquipementRepository.findById(equipementId)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement introuvable avec l'id : " + equipementId));

        vehicule.getEquipements().add(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule unassignFromEquipement(Long vehiculeId, Long equipementId) {
        Vehicule vehicule = getById(vehiculeId);
        Equipement equipement = iEquipementRepository.findById(equipementId)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement introuvable avec l'id : " + equipementId));

        vehicule.getEquipements().remove(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> getAllByCategorie(CategorieVehicule categorie) {
        return iVehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getAllByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return iVehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, min, max);
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findResponseById(Long id) {
        Vehicule vehicule = iVehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable avec l'id : " + id));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional
    public VehiculeResponseDTO createFromRequest(VehiculeRequestDTO dto) {
        if (iVehiculeRepository.existsByImmatriculation(dto.immatriculation())) {
            throw new IllegalArgumentException("Cette immatriculation est déjà utilisée");
        }
        Agence agence = iAgenceRepository.findById(dto.agenceId())
                .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable avec l'id : " + dto.agenceId()));
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        vehicule.setAgence(agence);
        return vehiculeMapper.toDto(iVehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAllResumes() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findAll());
    }

    private List<VehiculeResumeDTO> resumes(List<Vehicule> vehicules) {
        return vehiculeMapper.toResumeDtoList(vehicules);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByMarque(String marque) {
        return resumes(iVehiculeRepository.findByMarque(marque));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut) {
        return resumes(iVehiculeRepository.findByCategorieAndStatut(categorie, statut));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByTarif(BigDecimal min, BigDecimal max) {
        return resumes(iVehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByModele(String motCle) {
        return resumes(iVehiculeRepository.findByModeleContainingIgnoreCase(motCle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories) {
        return resumes(iVehiculeRepository.findByCategorieIn(categories));
    }

    @Override
    public boolean immatriculationExiste(String immatriculation) {
        return iVehiculeRepository.existsByImmatriculation(immatriculation);
    }

    @Override
    public long compterParStatut(StatutVehicule statut) {
        return iVehiculeRepository.countByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findTroisMoinsChers() {
        return resumes(iVehiculeRepository.findTop3ByOrderByTarifJournalierAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByAgence(Long agenceId) {
        return resumes(iVehiculeRepository.findByAgence_IdAgence(agenceId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findSansAgence() {
        return resumes(iVehiculeRepository.findByAgenceIsNull());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByVilleAgence(String ville) {
        return resumes(iVehiculeRepository.findByVilleAgence(ville));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByEquipement(String libelle) {
        return resumes(iVehiculeRepository.findByEquipement(libelle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n) {
        return resumes(iVehiculeRepository.findAvecAuMoinsNEquipements(n));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findReservesParClient(Long clientId) {
        return resumes(iVehiculeRepository.findReservesParClient(clientId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return resumes(iVehiculeRepository.findJamaisReserves());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date) {
        return resumes(iVehiculeRepository.findEnMaintenanceLe(date));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return iVehiculeRepository.compterParAgence();
    }

    @Scheduled(cron =  "* * * * * *") // Exécuter toutes les minutes
    @Override
    public void Alert() {
        log.info("Boukari Mohamed Raed");
    }
}

