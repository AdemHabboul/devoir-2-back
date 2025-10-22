package com.adem.vetements.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.adem.vetements.entities.Marque;

@RepositoryRestResource(path = "mar")
public interface MarqueRepository extends JpaRepository<Marque, Long> {

}
