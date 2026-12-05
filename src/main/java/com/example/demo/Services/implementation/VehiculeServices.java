package com.example.demo.Services.implementation;

import ch.qos.logback.classic.Logger;
import com.example.demo.Agence;
import com.example.demo.CategorieVehicule;
import com.example.demo.Repository.IAgenceRepository;
import com.example.demo.Repository.IVehiculeRepository;
import com.example.demo.Services.IVehiculeSercices;
import com.example.demo.StatutVehicule;
import com.example.demo.Vehicule;
import com.example.demo.web.ResourceNotFoundException;
import com.example.demo.web.dto.*;
import com.example.demo.web.mapper.IVehiculeMapper;
import com.example.demo.web.mapper.VIMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeServices implements IVehiculeSercices
{
    private final IVehiculeRepository ivehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IVehiculeMapper vehiculeMapper;
    private final VIMapper vIMapper;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return ivehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehicule(Long id) {
        return ivehiculeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
    }

    @Override
    public Vehicule updateVehicule(Long id,Vehicule vehicule) {
        return ivehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        ivehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAll() {

        return ivehiculeRepository.findAll();
    }

    @Override
    public Vehicule affectationAgence(Long idAgence, Long idVehicule) {
        Vehicule vehicule = getVehicule(idVehicule);
        Agence agence = iAgenceRepository.findById(idAgence).orElseThrow(() -> new EntityNotFoundException("agence not found"));
        vehicule.setAgence(agence);
        return  ivehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule affectationEquipement(Long idEquipement, Long idVehicule) {
        return null;
    }

    @Override
    public Vehicule unaffectationAgence(Long idAgence, Long idVehicule) {
        Vehicule vehicule = getVehicule(idVehicule);
        vehicule.setAgence(null);
        return ivehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule addVehicueleAndAssignToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence= iAgenceRepository.findById(idAgence).orElseThrow(() -> new EntityNotFoundException("agence not found"));
        vehicule.setAgence(agence);
        return  ivehiculeRepository.save(vehicule);
    }

    @Override
    /*public VehiculeDTO toDTO(Vehicule vehicule) {
        VehiculeDTO vehiculedto = new VehiculeDTO();
        vehiculedto.setImmatriculation(vehicule.getImmatriculation());
        vehiculedto.setMarque(vehicule.getMarque());
        vehiculedto.setModele(vehicule.getModele());
        vehiculedto.setTarifJournal(vehicule.getTarifJournal());
        vehiculedto.setNomAgence(vehicule.getAgence().getNom());
        return vehiculedto;
    }*/
    public VehiculeDTO getVehiculeDTO(Long id) {
        Vehicule vehicule = ivehiculeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
        return vehiculeMapper.toDTO(vehicule);
    }



    @Override
    public VehiculeDTO addVehiculeDTO(Vehicule vehicule) {
        Vehicule savedVehicule = ivehiculeRepository.save(vehicule);
        return vehiculeMapper.addVehicule(savedVehicule);
    }
    @Scheduled(cron="0 0 8 2 * 1")
    @Override
    public void allert() {
        System.out.println("Alert: This is a scheduled task running at 8 AM on the 2nd day of every month.");
    }





    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findById(Long id) {
        Vehicule vehicule = ivehiculeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable : " + id));
        return vIMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAll() {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findAll());
    }

    @Override
    @Transactional
    public VehiculeResponseDTO create(@Valid @RequestBody VehiculeRequestDTO dto) {
        Vehicule vehicule = vIMapper.toEntity(dto);
        Agence agence = iAgenceRepository.findById(dto.agenceId()).orElseThrow(() -> new ResourceNotFoundException("Agence introuvable : " + dto.agenceId()));
        vehicule.setAgence(agence);
        return vIMapper.toDto(ivehiculeRepository.save(vehicule));
    }


    @Override
    public List<VehiculeResumeDTO> findByMarque(String marque) {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findByMarque(marque));
    }
    @Override
    public List<VehiculeResumeDTO> findByCategorieEtStatut(CategorieVehicule categorie, StatutVehicule statut) {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findByCategorieAndStatut(categorie, statut));
    }
    @Override
    public List<VehiculeResumeDTO> findByTarif(BigDecimal min, BigDecimal max) {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findByTarifJournalBetweenOrderByTarifJournalAsc(min, max));
    }
    @Override
    public List<VehiculeResumeDTO> findByModele(String motCle) {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findByModeleContainingIgnoreCase(motCle));
    }
    @Override
    public List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories) {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findByCategorieIn(categories));
    }
    @Override
    public boolean immatriculationExiste(String immatriculation) {
        return ivehiculeRepository.existsByImmatriculation(immatriculation);
    }
    @Override
    public long compterParStatut(StatutVehicule statut) {
        return ivehiculeRepository.countByStatut(statut);
    }
    @Override
    public List<VehiculeResumeDTO> findMoinsChers() {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findTop3ByOrderByTarifJournalAsc());
    }
    @Override
    public List<VehiculeResumeDTO> findByAgence(Long agenceId) {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findByAgence_IdAgence(agenceId));
    }
    @Override
    public List<VehiculeResumeDTO> findSansAgence() {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findByAgenceIsNull());
    }
    @Override
    public List<VehiculeResumeDTO> findByVilleAgence(String ville) {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findByVilleAgence(ville));
    }
    @Override
    public List<VehiculeResumeDTO> findByEquipement(String libelle) {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findByEquipement(libelle));
    }
    @Override
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n) {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findAvecAuMoinsNEquipements(n));
    }
    @Override
    public List<VehiculeResumeDTO> findReservesParClient(Long clientId) {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findReservesParClient(clientId));
    }
    @Override
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findJamaisReserves());
    }
    @Override
    public List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date) {
        return vIMapper.toResumeDtoList(ivehiculeRepository.findEnMaintenanceLe(date));
    }
    @Override
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return ivehiculeRepository.compterParAgence();
    }


}
