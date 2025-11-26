package net.atos.alif.clients;

import net.atos.alif.clients.dto.EvaluateurDTO;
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
 * Interface EvaluateurFeignClient
 */
@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface EvaluateurFeignClient {

    String API_ROOT = "/api/v1/classes/Evaluateur";
	
	/**
	 * Create Evaluateur
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<EvaluateurDTO> createEvaluateur(@RequestBody EvaluateurDTO evaluateurDTO);
	
	/**
	 * Update Evaluateur
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<EvaluateurDTO> updateEvaluateur(@RequestBody EvaluateurDTO evaluateurDTO);
	
	/**
	 * Delete Evaluateur
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteEvaluateur(@PathVariable Long id);

	/**
	 * Find Evaluateur by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<EvaluateurDTO> findEvaluateurById(@PathVariable Long id);
	
	/**
	 * Find All Evaluateur
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<EvaluateurDTO>> findAllEvaluateurs();
}
