package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.SeancePersonnaliseeDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface SeancePersonnaliseeController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create SeancePersonnaliseeDTO", description = "Create a new SeancePersonnaliseeDTO", tags = "SeancePersonnaliseeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created SeancePersonnaliseeDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SeancePersonnaliseeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/seancePersonnalisee")
    ResponseEntity<SeancePersonnaliseeDTO> createSeancePersonnalisee(@RequestBody SeancePersonnaliseeDTO seancePersonnaliseeDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update SeancePersonnaliseeDTO", description = "Update a SeancePersonnaliseeDTO with new values", tags = "SeancePersonnaliseeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a SeancePersonnaliseeDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SeancePersonnaliseeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/seancePersonnalisee")
    ResponseEntity<SeancePersonnaliseeDTO> updateSeancePersonnalisee(@RequestBody SeancePersonnaliseeDTO seancePersonnaliseeDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all SeancePersonnaliseeDTOs", description = "Get a list of SeancePersonnaliseeDTOs", tags = "SeancePersonnaliseeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of SeancePersonnaliseeDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SeancePersonnaliseeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "SeancePersonnaliseeDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/seancePersonnalisee")
    ResponseEntity<List<SeancePersonnaliseeDTO>> findAllSeancePersonnalisees();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a SeancePersonnaliseeDTO", description = "Get a SeancePersonnaliseeDTO with a given id", tags = "SeancePersonnaliseeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a SeancePersonnaliseeDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SeancePersonnaliseeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "SeancePersonnaliseeDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/seancePersonnalisee/{id}")
    ResponseEntity<SeancePersonnaliseeDTO> findSeancePersonnaliseeById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a SeancePersonnaliseeDTO", description = "Delete a SeancePersonnaliseeDTO with a given id", tags = "SeancePersonnaliseeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a SeancePersonnaliseeDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = SeancePersonnaliseeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "SeancePersonnaliseeDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/seancePersonnalisee/{id}")
    void deleteSeancePersonnalisee(@PathVariable Long id);
}
