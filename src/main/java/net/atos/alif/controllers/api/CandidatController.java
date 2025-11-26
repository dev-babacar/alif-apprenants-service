package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.CandidatDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
//@CrossOrigin("*")
public interface CandidatController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create CandidatDTO", description = "Create a new CandidatDTO", tags = "CandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created CandidatDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/candidat")
    ResponseEntity<CandidatDTO> createCandidat(@RequestBody CandidatDTO candidatDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update CandidatDTO", description = "Update a CandidatDTO with new values", tags = "CandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a CandidatDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/candidat/{id}")
    ResponseEntity<CandidatDTO> updateCandidat(@RequestBody CandidatDTO candidatDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all CandidatDTOs", description = "Get a list of CandidatDTOs", tags = "CandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of CandidatDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CandidatDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/candidat")
    ResponseEntity<List<CandidatDTO>> findAllCandidats();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a CandidatDTO", description = "Get a CandidatDTO with a given id", tags = "CandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a CandidatDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CandidatDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/candidat/{id}")
    ResponseEntity<CandidatDTO> findCandidatById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a CandidatDTO", description = "Delete a CandidatDTO with a given id", tags = "CandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a CandidatDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "CandidatDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/candidat/{id}")
    void deleteCandidat(@PathVariable Long id);

    @Operation(summary = "Get paginated CandidatDTOs", description = "Get a paginated list of CandidatDTOs", tags = "CandidatDTOs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paginated list of CandidatDTOs", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = CandidatDTO.class))}),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    @GetMapping(value = APP_API_ROOT + "/candidat/findAllCandidatsPageable")
    ResponseEntity<Page<CandidatDTO>> findAllCandidatsPageable(Pageable pageable);

}
