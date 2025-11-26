package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.InscriptionClasseDTO;
import net.atos.alif.dto.CandidatRejeteDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface InscriptionClasseController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create InscriptionClasseDTO", description = "Create a new InscriptionClasseDTO", tags = "InscriptionClasseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created InscriptionClasseDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = InscriptionClasseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/inscriptionClasse")
    ResponseEntity<InscriptionClasseDTO> createInscriptionClasse(@RequestBody InscriptionClasseDTO inscriptionClasseDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update InscriptionClasseDTO", description = "Update a InscriptionClasseDTO with new values", tags = "InscriptionClasseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a InscriptionClasseDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = InscriptionClasseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/inscriptionClasse")
    ResponseEntity<InscriptionClasseDTO> updateInscriptionClasse(@RequestBody InscriptionClasseDTO inscriptionClasseDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all InscriptionClasseDTOs", description = "Get a list of InscriptionClasseDTOs", tags = "InscriptionClasseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of InscriptionClasseDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = InscriptionClasseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "InscriptionClasseDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/inscriptionClasse")
    ResponseEntity<List<InscriptionClasseDTO>> findAllInscriptionClasses();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a InscriptionClasseDTO", description = "Get a InscriptionClasseDTO with a given id", tags = "InscriptionClasseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a InscriptionClasseDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = InscriptionClasseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "InscriptionClasseDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/inscriptionClasse/{id}")
    ResponseEntity<InscriptionClasseDTO> findInscriptionClasseById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a InscriptionClasseDTO", description = "Delete a InscriptionClasseDTO with a given id", tags = "InscriptionClasseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a InscriptionClasseDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = InscriptionClasseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "InscriptionClasseDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/inscriptionClasse/{id}")
    void deleteInscriptionClasse(@PathVariable Long id);

    /**
     * Récupère la liste des candidats rejetés avec leurs détails complets
     */
    @Operation(summary = "Get rejected candidates", description = "Get a list of rejected candidates with their complete details from PostgreSQL", tags = "InscriptionClasseDTOs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of rejected candidates", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CandidatRejeteDTO.class))}),
            @ApiResponse(responseCode = "204", description = "No rejected candidates found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping(value = APP_API_ROOT + "/inscriptionClasse/rejetes-avec-details")
    ResponseEntity<List<CandidatRejeteDTO>> getCandidatsRejetes();

    /**
     * Récupère la liste des candidats par statut avec leurs détails
     */
    @Operation(summary = "Get candidates by status", description = "Get a list of candidates with a specific status and their complete details", tags = "InscriptionClasseDTOs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of candidates with the specified status", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = CandidatRejeteDTO.class))}),
            @ApiResponse(responseCode = "204", description = "No candidates found with the specified status"),
            @ApiResponse(responseCode = "400", description = "Bad request - invalid status parameter"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping(value = APP_API_ROOT + "/inscriptionClasse/par-statut/{statut}")
    ResponseEntity<List<CandidatRejeteDTO>> getCandidatsParStatut(@PathVariable String statut);

}
