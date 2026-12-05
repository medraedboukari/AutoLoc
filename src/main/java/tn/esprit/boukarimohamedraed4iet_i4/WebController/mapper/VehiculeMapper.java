package tn.esprit.boukarimohamedraed4iet_i4.WebController.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.Equipement;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.Vehicule;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.*;
import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {
    @Mapping(target = "id", source = "idvehicule")
    @Mapping(target = "agenceNom", source = "agence.nom")
    @Mapping(target = "equipements", source = "equipements")
    VehiculeResponseDTO toDto(Vehicule vehicule);
    @Mapping(target = "id", source = "idvehicule")
    VehiculeResumeDTO toResumeDto(Vehicule vehicule);
    List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);
    @Mapping(target = "idvehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO dto);
    default String toLibelle(Equipement equipement) { return equipement == null ? null : equipement.getLibelle(); }
}
