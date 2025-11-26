package net.atos.alif.clients;

import net.atos.alif.clients.dto.PersonneDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

/**
 * Interface PersonneFeignClient
 */
@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface PersonneFeignClient {

    String API_ROOT = "/api/v1/classes/personne";
	
	/**
	 * Create Personne
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<PersonneDTO> createPersonne(@RequestBody PersonneDTO personneDTO);
	
	/**
	 * Update Personne
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<PersonneDTO> updatePersonne(@RequestBody PersonneDTO personneDTO);
	
	/**
	 * Delete Personne
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deletePersonne(@PathVariable Long id);

	/**
	 * Find Personne by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<PersonneDTO> findPersonneById(@PathVariable Long id);
	
	/**
	 * Find All Personne
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<PersonneDTO>> findAllPersonnes();
}
