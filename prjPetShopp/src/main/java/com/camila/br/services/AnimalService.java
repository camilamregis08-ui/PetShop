package com.camila.br.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.camila.br.entities.Animal;
import com.camila.br.repositories.AnimalRepository;

@Service
public class AnimalService {

	private final AnimalRepository animalreporitory;

	public AnimalService(AnimalRepository animalreporitory) {
		this.animalreporitory = animalreporitory;
	}

	public Animal getAnimalByid(Long id) {
		return animalreporitory.findById(id).orElse(null);
	}

	public List<Animal> getTodosAnimal() {
		
		return animalreporitory.findAll();
	}

	public Animal salvarAnimal(Animal animal) {
		return animalreporitory.save(animal);
	}

	public void deleteAnimal(Long id) {
		animalreporitory.deleteById(id);
	}
}

