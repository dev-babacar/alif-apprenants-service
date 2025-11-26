package net.atos.alif.clients;

import net.atos.alif.clients.dto.SeanceDTO;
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
 * Interface SeanceFeignClient
 */
@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface SeanceFeignClient {

    String API_ROOT = "/api/v1/classes/Seance";
	
	/**
	 * Create Seance
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<SeanceDTO> createSeance(@RequestBody SeanceDTO seanceDTO);
	
	/**
	 * Update Seance
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<SeanceDTO> updateSeance(@RequestBody SeanceDTO seanceDTO);
	
	/**
	 * Delete Seance
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteSeance(@PathVariable Long id);

	/**
	 * Find Seance by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<SeanceDTO> findSeanceById(@PathVariable Long id);
	
	/**
	 * Find All Seance
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<SeanceDTO>> findAllSeances();
}
