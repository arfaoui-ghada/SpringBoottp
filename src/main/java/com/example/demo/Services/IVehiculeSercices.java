package com.example.demo.Services;

import com.example.demo.Vehicule;
import com.example.demo.web.dto.VehiculeDTO;

import java.util.List;

public interface IVehiculeSercices
{
    Vehicule addVehicule (Vehicule vehicule);
    Vehicule getVehicule(Long id);
    Vehicule updateVehicule (Long id, Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAll();
    Vehicule affectationAgence(Long idAgence, Long idVehicule);
    Vehicule affectationEquipement(Long idEquipement, Long idVehicule);
    Vehicule unaffectationAgence(Long idAgence, Long idVehicule);
    Vehicule addVehicueleAndAssignToAgence(Vehicule vehicule, Long idAgence);
    //VehiculeDTO toDTO(Vehicule vehicule);
    VehiculeDTO getVehiculeDTO(Long id);
}
