package com.example.school.repositories;

import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EleveRepository extends JpaRepository<Eleve, Long> {

    List<Eleve> findByFiliere(Filiere filiere);

    @Query("SELECT e FROM Eleve e WHERE LOWER(e.nom) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(e.prenom) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Eleve> searchByNomOrPrenom(String keyword);
}