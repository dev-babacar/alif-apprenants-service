package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import net.atos.alif.dto.CandidatDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.ApprenantDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface ApprenantController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create ApprenantDTO", description = "Create a new ApprenantDTO", tags = "ApprenantDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created ApprenantDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApprenantDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/apprenant")
    ResponseEntity<ApprenantDTO> createApprenant(@RequestBody ApprenantDTO apprenantDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update ApprenantDTO", description = "Update a ApprenantDTO with new values", tags = "ApprenantDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a ApprenantDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApprenantDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/apprenant")
    ResponseEntity<ApprenantDTO> updateApprenant(@RequestBody ApprenantDTO apprenantDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all ApprenantDTOs", description = "Get a list of ApprenantDTOs", tags = "ApprenantDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of ApprenantDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApprenantDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ApprenantDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/apprenant")
    ResponseEntity<List<ApprenantDTO>> findAllApprenants();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a ApprenantDTO", description = "Get a ApprenantDTO with a given id", tags = "ApprenantDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a ApprenantDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApprenantDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ApprenantDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/apprenant/{id}")
    ResponseEntity<ApprenantDTO> findApprenantById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a ApprenantDTO", description = "Delete a ApprenantDTO with a given id", tags = "ApprenantDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a ApprenantDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApprenantDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ApprenantDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/apprenant/{id}")
    void deleteApprenant(@PathVariable Long id);

    // Start user code
    @Operation(summary = "Get a ApprenantDTO", description = "Get a ApprenantDTO with a given matricule", tags = "ApprenantDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a ApprenantDTO with a given matricule", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApprenantDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ApprenantDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/apprenant/matricule/{matricule}")
    ResponseEntity<ApprenantDTO> findApprenantByMatricule(@PathVariable  String matricule);

    @Operation(summary = "Get paginated ApprenantDTOs", description = "Get a paginated list of ApprenantDTOs", tags = "ApprenantDTOs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paginated list of ApprenantDTOs", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ApprenantDTO.class))}),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    @GetMapping(value = APP_API_ROOT + "/apprenant/findAllApprenantsPageable")
    ResponseEntity<Page<ApprenantDTO>> findAllApprenantsPageable(Pageable pageable);

// End user code
}
