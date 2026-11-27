package com.example.demo.Services.implementation;

import com.example.demo.Agence;
import com.example.demo.Equipement;
import com.example.demo.Repository.IEquipementRepository;
import com.example.demo.Services.IAgenceServices;
import com.example.demo.Services.IEquipementServices;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EquipementServices implements IEquipementServices {
    private IEquipementRepository iEquipementRepository;

    @Override
    public Equipement addEquipement(Equipement equipement) {
        return iEquipementRepository.save(equipement);
    }

    @Override
    public Equipement getEquipement(Long id) {
        return null;
    }

    @Override
    public Equipement updateEquipement(Long id, Equipement equipement) {
        return null;
    }

    @Override
    public void deleteEquipement(Long id) {

    }

    @Override
    public List<Equipement> getAll() {
        return List.of();
    }
}
