package com.example.demo.web.controller;

import com.example.demo.Services.IVehiculeSercices;
import com.example.demo.Vehicule;
import com.example.demo.web.dto.VehiculeDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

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
    @GetMapping("{id}")
    Vehicule getVehicule(@PathVariable Long id){
        return iVehiculeServices.getVehicule(id);
    }
    @PutMapping("{id}")
    Vehicule modifierVehicule(@PathVariable Long id ,@RequestBody Vehicule vehicule)
    {
        return iVehiculeServices.updateVehicule(id,vehicule);
    }
    @DeleteMapping("{id}")
    void deleteVehicule(@PathVariable Long id){
        iVehiculeServices.deleteVehicule(id);

    }
    @ApiResponse( responseCode = "200")
    @Operation(summary = "yjibli les vehicules")
    @GetMapping
    List<Vehicule> afficherVehicule(){
        return iVehiculeServices.getAll();
    }
    @PutMapping("{idVehicule}/{idAgence}")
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
}
