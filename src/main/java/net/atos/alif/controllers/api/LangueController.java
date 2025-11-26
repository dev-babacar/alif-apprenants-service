package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.LangueDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface LangueController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create LangueDTO", description = "Create a new LangueDTO", tags = "LangueDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created LangueDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = LangueDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/langue")
    ResponseEntity<LangueDTO> createLangue(@RequestBody LangueDTO langueDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update LangueDTO", description = "Update a LangueDTO with new values", tags = "LangueDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a LangueDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = LangueDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/langue")
    ResponseEntity<LangueDTO> updateLangue(@RequestBody LangueDTO langueDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all LangueDTOs", description = "Get a list of LangueDTOs", tags = "LangueDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of LangueDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = LangueDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "LangueDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/langue")
    ResponseEntity<List<LangueDTO>> findAllLangues();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a LangueDTO", description = "Get a LangueDTO with a given id", tags = "LangueDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a LangueDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = LangueDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "LangueDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/langue/{id}")
    ResponseEntity<LangueDTO> findLangueById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a LangueDTO", description = "Delete a LangueDTO with a given id", tags = "LangueDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a LangueDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = LangueDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "LangueDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/langue/{id}")
    void deleteLangue(@PathVariable Long id);
}
