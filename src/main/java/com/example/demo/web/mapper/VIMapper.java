package com.example.demo.web.mapper;

import com.example.demo.Equipement;
import com.example.demo.Vehicule;
import com.example.demo.web.dto.VehiculeRequestDTO;
import com.example.demo.web.dto.VehiculeResponseDTO;
import com.example.demo.web.dto.VehiculeResumeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;
@Mapper(componentModel = "spring")
public interface VIMapper {

    @Mapping(source = "idVehicule", target = "id")
    @Mapping(source = "tarifJournal", target = "tarifJournalier")
    @Mapping(source = "agence.nom", target = "nomAgence")
    @Mapping(source = "equipements", target = "libellesEquipements")
    VehiculeResponseDTO toDto(Vehicule vehicule);

    @Mapping(source = "idVehicule", target = "id")
    VehiculeResumeDTO toResumeDto(Vehicule vehicule);

    List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(source = "tarifJournalier", target = "tarifJournal")
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenance", ignore = true) // adaptez au nom dans votre entité
    Vehicule toEntity(VehiculeRequestDTO dto);

    default String toLibelle(Equipement equipement) {
        return equipement.getLibelle();
    }
}