package com.example.demo.Repository;

import com.example.demo.CategorieVehicule;
import com.example.demo.Reservation;
import com.example.demo.StatutVehicule;
import com.example.demo.Vehicule;
import com.example.demo.web.dto.NbVehiculesAgenceDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


public interface IVehiculeRepository extends JpaRepository<Vehicule,Long> {

    @Query("select v from Vehicule v join v.agence a where a.ville = :ville")
    List<Vehicule> findByVilleAgence(@Param("ville") String ville);
    @Query("select distinct v from Vehicule v join v.equipements e where e.libelle = :libelle")
    List<Vehicule> findByEquipement(@Param("libelle") String libelle);
    @Query("select v from Vehicule v join v.equipements e group by  v having count(e) >= :n")
    List<Vehicule> findAvecAuMoinsNEquipements(@Param("n") long n);
    @Query("select distinct v from Vehicule v join v.reservations r join r.client c where c.idClient = :clientId")
    List<Vehicule> findReservesParClient(@Param("clientId") Long clientId);
    @Query("select v from Vehicule v left join v.reservations r where r is null")
    List<Vehicule> findJamaisReserves();
    @Query("select distinct v from Vehicule v join v.maintenance m where m.dateDebut <= :date and (m.dateFin is null or m.dateFin >= :date)")
    List<Vehicule> findEnMaintenanceLe(@Param("date") LocalDate date);
    @Query("select v from Vehicule v left join fetch v.agence left join fetch v.equipements where v.idVehicule = :id")
    Optional<Vehicule> findByIdAvecEquipements(@Param("id") Long id);
    @Query("select new com.example.demo.web.dto.NbVehiculesAgenceDTO(a.nom, COUNT(v)) from Agence a left join a.vehicules v group by  a.idAgence, a.nom")
    List<NbVehiculesAgenceDTO> compterParAgence();


    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<Vehicule> findByTarifJournalBetweenOrderByTarifJournalAsc(BigDecimal min, BigDecimal max);
    List<Vehicule> findByModeleContainingIgnoreCase(String motCle);
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<Vehicule> findTop3ByOrderByTarifJournalAsc();
    List<Vehicule> findByAgence_IdAgence(Long agenceId);
    List<Vehicule> findByAgenceIsNull();


}
