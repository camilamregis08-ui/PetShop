package com.camila.br.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.camila.br.entities.Animal;
import com.camila.br.services.AnimalService;

@RestController
@RequestMapping("/animais")
public class AnimalController {

private final AnimalService animalservice;
	
	public AnimalController(AnimalService animalservice) {
	    this.animalservice = animalservice;
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Animal> getAnimal(@PathVariable Long id){
		Animal animal = animalservice.getAnimalByid(id);
		if(animal != null) {
			return ResponseEntity.ok(animal);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping
	public List<Animal> getAllJogos(){
		return animalservice.getTodosAnimal();
		}
	

	@PostMapping("/create")
	public Animal createJogo(@RequestParam("name")String name,
			@RequestParam("tipo") String tipo,
			@RequestParam("idade") double idade,
			@RequestParam("raca") String raca,
			@RequestParam("sexo") String sexo,
			@RequestParam("thumbnail") MultipartFile thumbnail) throws IOException	{
		byte[] imageBytes = thumbnail.getBytes();
		Animal animal = new Animal();
		animal.setName(name);
	    animal.setTipo(tipo);
		animal.setIdade(idade);
		animal.setRaca(raca);
		animal.setSexo(sexo);
		animal.setThumbnail(imageBytes);
		
		
		return animalservice.salvarAnimal(animal);
	}


}
