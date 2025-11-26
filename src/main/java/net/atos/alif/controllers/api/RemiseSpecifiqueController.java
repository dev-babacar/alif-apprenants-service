package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.RemiseSpecifiqueDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface RemiseSpecifiqueController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create RemiseSpecifiqueDTO", description = "Create a new RemiseSpecifiqueDTO", tags = "RemiseSpecifiqueDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created RemiseSpecifiqueDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = RemiseSpecifiqueDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/remiseSpecifique")
    ResponseEntity<RemiseSpecifiqueDTO> createRemiseSpecifique(@RequestBody RemiseSpecifiqueDTO remiseSpecifiqueDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update RemiseSpecifiqueDTO", description = "Update a RemiseSpecifiqueDTO with new values", tags = "RemiseSpecifiqueDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a RemiseSpecifiqueDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = RemiseSpecifiqueDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/remiseSpecifique")
    ResponseEntity<RemiseSpecifiqueDTO> updateRemiseSpecifique(@RequestBody RemiseSpecifiqueDTO remiseSpecifiqueDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all RemiseSpecifiqueDTOs", description = "Get a list of RemiseSpecifiqueDTOs", tags = "RemiseSpecifiqueDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of RemiseSpecifiqueDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = RemiseSpecifiqueDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "RemiseSpecifiqueDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/remiseSpecifique")
    ResponseEntity<List<RemiseSpecifiqueDTO>> findAllRemiseSpecifiques();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a RemiseSpecifiqueDTO", description = "Get a RemiseSpecifiqueDTO with a given id", tags = "RemiseSpecifiqueDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a RemiseSpecifiqueDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = RemiseSpecifiqueDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "RemiseSpecifiqueDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/remiseSpecifique/{id}")
    ResponseEntity<RemiseSpecifiqueDTO> findRemiseSpecifiqueById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a RemiseSpecifiqueDTO", description = "Delete a RemiseSpecifiqueDTO with a given id", tags = "RemiseSpecifiqueDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a RemiseSpecifiqueDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = RemiseSpecifiqueDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "RemiseSpecifiqueDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/remiseSpecifique/{id}")
    void deleteRemiseSpecifique(@PathVariable Long id);
}
