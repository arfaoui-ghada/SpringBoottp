package com.example.demo.web.controller;

import com.example.demo.CategorieVehicule;
import com.example.demo.Services.IVehiculeSercices;
import com.example.demo.StatutVehicule;
import com.example.demo.Vehicule;
import com.example.demo.web.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Tag(name ="VehiculeGhada", description = "Gestion : vehicule")
@RestController
@RequiredArgsConstructor
@RequestMapping("vehicule")
public class VehiculeController {
    private final IVehiculeSercices iVehiculeServices;
    @PostMapping("add")
    Vehicule createVehicule (@RequestBody Vehicule vehicule){
        return iVehiculeServices.addVehicule(vehicule);
    }
   /* @GetMapping("/aaaaa/{id}")
    Vehicule getVehicule(@PathVariable Long id){
        return iVehiculeServices.getVehicule(id);
    }*/
    @PutMapping("{id}")
    Vehicule modifierVehicule(@PathVariable Long id ,@RequestBody Vehicule vehicule)
    {
        return iVehiculeServices.updateVehicule(id,vehicule);
    }
    @DeleteMapping("{id}")
    void deleteVehicule(@PathVariable Long id){
        iVehiculeServices.deleteVehicule(id);

    }
    /*@ApiResponse( responseCode = "200")
    @Operation(summary = "yjibli les vehicules")
    @GetMapping
    List<Vehicule> afficherVehicule(){
        return iVehiculeServices.getAll();
    }*/
    @PutMapping("/assign/{idVehicule}/{idAgence}")
    Vehicule assignToAgence (@PathVariable Long idVehicule, @PathVariable Long idAgence)
    {
        return iVehiculeServices.affectationAgence(idVehicule,idAgence);
    }
    @PutMapping("unnassign/{idVehicule}/{idAgence}")
    Vehicule unassignToAgence (@PathVariable Long idVehicule, @PathVariable Long idAgence)
    {
        return iVehiculeServices.unaffectationAgence(idVehicule,idAgence);
    }
    @PostMapping("/addVehiculeAndAssighToAgence/{idAgence}")
    Vehicule addVehiculeAndAssighToAgence(@RequestBody Vehicule vehicule, @PathVariable Long idAgence){
        return iVehiculeServices.addVehicueleAndAssignToAgence(vehicule,idAgence);
    }
    @GetMapping("/getDTO/{idVehicule}")
    VehiculeDTO getVehiculeDTO(@PathVariable Long idVehicule){
        return iVehiculeServices.getVehiculeDTO(idVehicule);
    }
    @PostMapping("/addVehiculeDTO")
    VehiculeDTO addVehiculeDTO( @Valid  @RequestBody Vehicule vehicule){
        return iVehiculeServices.addVehiculeDTO(vehicule);}

    @GetMapping("/all")
    public List<VehiculeResumeDTO> findAll() {
        return iVehiculeServices.findAll();
    }

    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return iVehiculeServices.findById(id);
    }

    @PostMapping("/create")
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(iVehiculeServices.create(dto));
    }


    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return iVehiculeServices.findByMarque(marque);
    }
    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieEtStatut(@PathVariable CategorieVehicule categorie,@PathVariable StatutVehicule statut) {
        return iVehiculeServices.findByCategorieEtStatut(categorie, statut);
    }
    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarif(@PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return iVehiculeServices.findByTarif(min, max);
    }
    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) {
        return iVehiculeServices.findByModele(motCle);
    }
    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return iVehiculeServices.findByCategories(categories);
    }
    @GetMapping("/recherche/existe/{immatriculation}")
    public boolean immatriculationExiste(@PathVariable String immatriculation) {
        return iVehiculeServices.immatriculationExiste(immatriculation);
    }
    @GetMapping("/recherche/nombre/{statut}")
    public long compterParStatut(@PathVariable StatutVehicule statut) {
        return iVehiculeServices.compterParStatut(statut);
    }
    @GetMapping("/recherche/moins-chers")
    public List<VehiculeResumeDTO> findMoinsChers() {
        return iVehiculeServices.findMoinsChers();
    }
    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return iVehiculeServices.findByAgence(agenceId);
    }
    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return iVehiculeServices.findSansAgence();
    }
    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVille(@PathVariable String ville) {
        return iVehiculeServices.findByVilleAgence(ville);
    }
    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return iVehiculeServices.findByEquipement(libelle);
    }
    @GetMapping("/equipements/min/{n}")
    public List<VehiculeResumeDTO> findAvecAuMoinsN(@PathVariable long n) {
        return iVehiculeServices.findAvecAuMoinsNEquipements(n);
    }
    @GetMapping("/client/{clientId}")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return iVehiculeServices.findReservesParClient(clientId);
    }
    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return iVehiculeServices.findJamaisReserves();
    }
    @GetMapping("/maintenance/{date}")
    public List<VehiculeResumeDTO> findEnMaintenance(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return iVehiculeServices.findEnMaintenanceLe(date);
    }
    @GetMapping("/agences/nombre")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return iVehiculeServices.compterParAgence();
    }
    }


