package com.camila.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.camila.br.entities.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Long> {

}
