package com.example.school.repositories;

import com.example.school.entities.Cours;
import com.example.school.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {

    Optional<Cours> findByCode(String code);

    @Query("SELECT c FROM Cours c JOIN c.filieres f WHERE f.id = :filiereId")
    List<Cours> findByFiliereId(Long filiereId);
}