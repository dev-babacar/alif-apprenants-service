package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.ResultatTestDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface ResultatTestController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create ResultatTestDTO", description = "Create a new ResultatTestDTO", tags = "ResultatTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created ResultatTestDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ResultatTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/resultatTest")
    ResponseEntity<ResultatTestDTO> createResultatTest(@RequestBody ResultatTestDTO resultatTestDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update ResultatTestDTO", description = "Update a ResultatTestDTO with new values", tags = "ResultatTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a ResultatTestDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ResultatTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/resultatTest")
    ResponseEntity<ResultatTestDTO> updateResultatTest(@RequestBody ResultatTestDTO resultatTestDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all ResultatTestDTOs", description = "Get a list of ResultatTestDTOs", tags = "ResultatTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of ResultatTestDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ResultatTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ResultatTestDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/resultatTest")
    ResponseEntity<List<ResultatTestDTO>> findAllResultatTests();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a ResultatTestDTO", description = "Get a ResultatTestDTO with a given id", tags = "ResultatTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a ResultatTestDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ResultatTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ResultatTestDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/resultatTest/{id}")
    ResponseEntity<ResultatTestDTO> findResultatTestById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a ResultatTestDTO", description = "Delete a ResultatTestDTO with a given id", tags = "ResultatTestDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a ResultatTestDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ResultatTestDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ResultatTestDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/resultatTest/{id}")
    void deleteResultatTest(@PathVariable Long id);
}
