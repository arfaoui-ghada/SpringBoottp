package com.example.demo.Services.implementation;

import com.example.demo.Agence;
import com.example.demo.Repository.IAgenceRepository;
import com.example.demo.Repository.IVehiculeRepository;
import com.example.demo.Services.IVehiculeSercices;
import com.example.demo.Vehicule;
import com.example.demo.web.dto.VehiculeDTO;
import com.example.demo.web.mapper.IVehiculeMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class VehiculeServices implements IVehiculeSercices
{
    private final IVehiculeRepository ivehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IVehiculeMapper vehiculeMapper;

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


}
