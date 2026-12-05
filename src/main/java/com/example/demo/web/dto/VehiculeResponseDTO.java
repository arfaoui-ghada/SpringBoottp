package com.example.demo.web.dto;

import com.example.demo.CategorieVehicule;
import com.example.demo.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeResponseDTO(
                    Long id,
                    String immatriculation,
                    String marque,
                    String modele,
                    CategorieVehicule categorie,
                    BigDecimal tarifJournalier,
                    StatutVehicule statut,
                    String nomAgence,
                    List<String> libellesEquipements
) { }