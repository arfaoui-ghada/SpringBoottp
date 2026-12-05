package com.example.demo.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeDTO {
    @NotNull(message = "L'immatriculation ne peut pas être nulle")
    private String immatriculation ;
    @NotBlank(message = "La marque ne peut pas être vide")
    private String marque ;
    private String modele;
    @NotNull(message = "Le tarif journalier ne peut pas être nul")
    @Positive(message = "Le tarif journalier doit être positif")
    private BigDecimal tarifJournal;
    private String nomAgence;
}
