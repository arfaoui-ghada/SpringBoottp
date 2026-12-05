package com.example.demo.web.dto;

import com.example.demo.Agence;
import com.example.demo.CategorieVehicule;
import com.example.demo.Equipement;
import com.example.demo.StatutVehicule;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeRequestDTO(
                        @NotBlank(message = "L'immatriculation est obligatoire")
                        @Pattern(regexp = "^\\d{1,3}TU\\d{1,4}$" , message = "L'immatriculation doit être au format XXXTUYYYY")
                        String immatriculation,
                        @NotBlank(message = "La marque est obligatoire")
                        @Size(max = 30, message = "La marque : 30 caractères maximum")
                        String marque,
                        @NotBlank(message = "Le modèle est obligatoire")
                        @Size(max = 30, message = "Le modèle : 30 caractères maximum")
                        String modele,
                        @NotNull(message = "La catégorie est obligatoire")
                        CategorieVehicule categorie,
                        @NotNull(message = "Le tarif est obligatoire")
                        @Positive(message = "Le tarif doit être strictement positif")
                        BigDecimal tarifJournalier,
                        @NotNull(message = "L'agence est obligatoire")
                        Long agenceId
) { }
