package com.example.demo.Services;

import com.example.demo.CategorieVehicule;
import com.example.demo.StatutVehicule;
import com.example.demo.Vehicule;
import com.example.demo.web.dto.*;

import java.math.BigDecimal;
import java.time.LocalDate;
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
    VehiculeDTO addVehiculeDTO(Vehicule vehicule);
    void allert();
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);


    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieEtStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarif(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModele(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean immatriculationExiste(String immatriculation);
    long compterParStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findMoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    List<NbVehiculesAgenceDTO> compterParAgence();
}
