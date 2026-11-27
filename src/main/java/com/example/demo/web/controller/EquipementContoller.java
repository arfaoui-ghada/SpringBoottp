package com.example.demo.web.controller;

import com.example.demo.Equipement;
import com.example.demo.Services.IEquipementServices;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("equipement")
public class EquipementContoller {
    private final IEquipementServices iequipementServices;
    @PostMapping("add")
    Equipement addEquipement (@RequestBody Equipement equipement){
        return iequipementServices.addEquipement(equipement);
    }
}
