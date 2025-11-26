package net.atos.alif.clients;

import net.atos.alif.clients.dto.FormateurDTO;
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
 * Interface FormateurFeignClient
 */
@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface FormateurFeignClient {

    String API_ROOT = "/api/v1/classes/formateur";
	
	/**
	 * Create Formateur
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<FormateurDTO> createFormateur(@RequestBody FormateurDTO formateurDTO);
	
	/**
	 * Update Formateur
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<FormateurDTO> updateFormateur(@RequestBody FormateurDTO formateurDTO);
	
	/**
	 * Delete Formateur
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteFormateur(@PathVariable Long id);

	/**
	 * Find Formateur by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<FormateurDTO> findFormateurById(@PathVariable Long id);
	
	/**
	 * Find All Formateur
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<FormateurDTO>> findAllFormateurs();
}
