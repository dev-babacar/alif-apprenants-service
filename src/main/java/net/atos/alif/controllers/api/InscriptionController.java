package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.InscriptionDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface InscriptionController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create InscriptionDTO", description = "Create a new InscriptionDTO", tags = "InscriptionDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created InscriptionDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = InscriptionDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/inscription")
    ResponseEntity<InscriptionDTO> createInscription(@RequestBody InscriptionDTO inscriptionDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update InscriptionDTO", description = "Update a InscriptionDTO with new values", tags = "InscriptionDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a InscriptionDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = InscriptionDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/inscription")
    ResponseEntity<InscriptionDTO> updateInscription(@RequestBody InscriptionDTO inscriptionDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all InscriptionDTOs", description = "Get a list of InscriptionDTOs", tags = "InscriptionDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of InscriptionDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = InscriptionDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "InscriptionDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/inscription")
    ResponseEntity<List<InscriptionDTO>> findAllInscriptions();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a InscriptionDTO", description = "Get a InscriptionDTO with a given id", tags = "InscriptionDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a InscriptionDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = InscriptionDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "InscriptionDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/inscription/{id}")
    ResponseEntity<InscriptionDTO> findInscriptionById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a InscriptionDTO", description = "Delete a InscriptionDTO with a given id", tags = "InscriptionDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a InscriptionDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = InscriptionDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "InscriptionDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/inscription/{id}")
    void deleteInscription(@PathVariable Long id);
}
