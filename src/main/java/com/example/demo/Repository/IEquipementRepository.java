package com.example.demo.Repository;


import com.example.demo.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEquipementRepository extends JpaRepository<Equipement,Long> {
}
