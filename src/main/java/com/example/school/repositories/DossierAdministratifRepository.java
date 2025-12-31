package com.example.school.repositories;

import com.example.school.entities.DossierAdministratif;
import com.example.school.entities.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DossierAdministratifRepository extends JpaRepository<DossierAdministratif, Long> {

    Optional<DossierAdministratif> findByEleve(Eleve eleve);

    Optional<DossierAdministratif> findByNumeroInscription(String numeroInscription);
}