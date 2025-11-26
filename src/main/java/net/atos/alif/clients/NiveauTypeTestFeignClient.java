package net.atos.alif.clients;

import net.atos.alif.clients.dto.NiveauTypeTestDTO;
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
 * Interface NiveauTypeTestFeignClient
 */
@FeignClient(name = "alif-classes-service", url = "http://localhost:8086")
public interface NiveauTypeTestFeignClient {

    String API_ROOT = "/api/v1/classes/NiveauTypeTest";
	
	/**
	 * Create NiveauTypeTest
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<NiveauTypeTestDTO> createNiveauTypeTest(@RequestBody NiveauTypeTestDTO niveauTypeTestDTO);
	
	/**
	 * Update NiveauTypeTest
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<NiveauTypeTestDTO> updateNiveauTypeTest(@RequestBody NiveauTypeTestDTO niveauTypeTestDTO);
	
	/**
	 * Delete NiveauTypeTest
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteNiveauTypeTest(@PathVariable Long id);

	/**
	 * Find NiveauTypeTest by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<NiveauTypeTestDTO> findNiveauTypeTestById(@PathVariable Long id);
	
	/**
	 * Find All NiveauTypeTest
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<NiveauTypeTestDTO>> findAllNiveauTypeTests();
}
