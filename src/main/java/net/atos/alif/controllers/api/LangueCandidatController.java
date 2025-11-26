package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.LangueCandidatDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface LangueCandidatController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create LangueCandidatDTO", description = "Create a new LangueCandidatDTO", tags = "LangueCandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created LangueCandidatDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = LangueCandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/langueCandidat")
    ResponseEntity<LangueCandidatDTO> createLangueCandidat(@RequestBody LangueCandidatDTO langueCandidatDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update LangueCandidatDTO", description = "Update a LangueCandidatDTO with new values", tags = "LangueCandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a LangueCandidatDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = LangueCandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/langueCandidat")
    ResponseEntity<LangueCandidatDTO> updateLangueCandidat(@RequestBody LangueCandidatDTO langueCandidatDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all LangueCandidatDTOs", description = "Get a list of LangueCandidatDTOs", tags = "LangueCandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of LangueCandidatDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = LangueCandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "LangueCandidatDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/langueCandidat")
    ResponseEntity<List<LangueCandidatDTO>> findAllLangueCandidats();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a LangueCandidatDTO", description = "Get a LangueCandidatDTO with a given id", tags = "LangueCandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a LangueCandidatDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = LangueCandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "LangueCandidatDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/langueCandidat/{id}")
    ResponseEntity<LangueCandidatDTO> findLangueCandidatById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a LangueCandidatDTO", description = "Delete a LangueCandidatDTO with a given id", tags = "LangueCandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a LangueCandidatDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = LangueCandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "LangueCandidatDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/langueCandidat/{id}")
    void deleteLangueCandidat(@PathVariable Long id);
}
