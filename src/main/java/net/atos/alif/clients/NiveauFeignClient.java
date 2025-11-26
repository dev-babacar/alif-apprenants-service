package net.atos.alif.clients;

import net.atos.alif.clients.dto.NiveauDTO;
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
 * Interface NiveauFeignClient
 */
@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface NiveauFeignClient {

    String API_ROOT = "/api/v1/classes/niveau";
	
	/**
	 * Create Niveau
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<NiveauDTO> createNiveau(@RequestBody NiveauDTO niveauDTO);
	
	/**
	 * Update Niveau
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<NiveauDTO> updateNiveau(@RequestBody NiveauDTO niveauDTO);
	
	/**
	 * Delete Niveau
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteNiveau(@PathVariable Long id);

	/**
	 * Find Niveau by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<NiveauDTO> findNiveauById(@PathVariable Long id);
	
	/**
	 * Find All Niveau
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<NiveauDTO>> findAllNiveaus();
}
