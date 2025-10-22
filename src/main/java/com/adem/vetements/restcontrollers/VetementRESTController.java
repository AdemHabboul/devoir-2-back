package com.adem.vetements.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.adem.vetements.entities.Vetement;
import com.adem.vetements.service.VetementService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class VetementRESTController {
	@Autowired
	VetementService vetementService;
	
	@RequestMapping(path="all",method =RequestMethod.GET)
	public List<Vetement> getAllVetements() {
		return vetementService.getAllVetements();
	 } 		
	
	@RequestMapping(value="/getbyid/{id}",method = RequestMethod.GET)
	//@GetMapping("/getbyid/{id}")
	public Vetement getVetementById(@PathVariable("id") Long id) {	
		return vetementService.getVetement(id);
    }
	
	@RequestMapping(value="/addvet",method = RequestMethod.POST)
	//@PostMapping("/addvet")
	public Vetement createVetement(@RequestBody Vetement vetement) {
		return vetementService.saveVetement(vetement);
	}

	@RequestMapping(value="/updatevet",method = RequestMethod.PUT)
	//@PutMapping("/updatevet")
	public Vetement updateVetement(@RequestBody Vetement vetement) {
		return vetementService.updateVetement(vetement);
	}

	@RequestMapping(value="/delvet/{id}",method = RequestMethod.DELETE)
	//@DeleteMapping("/delvet/{id}")
	public void deleteVetement(@PathVariable("id") Long id)
	{
		vetementService.deleteVetementById(id);
	}
	
	@RequestMapping(value="/vetsmar/{idMar}",method = RequestMethod.GET)
	public List<Vetement> getVetementsByMarId(@PathVariable("idMar") Long idMar) {
		return vetementService.findByMarqueIdMar(idMar);
	 }

	
	@GetMapping("/auth")
	Authentication getAuth(Authentication auth)
	{
	return auth;
	}

}
