package com.example.demo.web.mapper;

import com.example.demo.Vehicule;
import com.example.demo.web.dto.VehiculeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
@Mapper(componentModel = "spring")
public interface IVehiculeMapper {
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "tarifJournal", target = "tarifJournal")
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeDTO toDTO(Vehicule vehicule);
    VehiculeDTO addVehicule(Vehicule vehicule);
}
