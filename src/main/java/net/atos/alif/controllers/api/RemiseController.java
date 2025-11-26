package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.RemiseDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface RemiseController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create RemiseDTO", description = "Create a new RemiseDTO", tags = "RemiseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created RemiseDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = RemiseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/remise")
    ResponseEntity<RemiseDTO> createRemise(@RequestBody RemiseDTO remiseDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update RemiseDTO", description = "Update a RemiseDTO with new values", tags = "RemiseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a RemiseDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = RemiseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/remise")
    ResponseEntity<RemiseDTO> updateRemise(@RequestBody RemiseDTO remiseDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all RemiseDTOs", description = "Get a list of RemiseDTOs", tags = "RemiseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of RemiseDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = RemiseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "RemiseDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/remise")
    ResponseEntity<List<RemiseDTO>> findAllRemises();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a RemiseDTO", description = "Get a RemiseDTO with a given id", tags = "RemiseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a RemiseDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = RemiseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "RemiseDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/remise/{id}")
    ResponseEntity<RemiseDTO> findRemiseById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a RemiseDTO", description = "Delete a RemiseDTO with a given id", tags = "RemiseDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a RemiseDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = RemiseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "RemiseDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/remise/{id}")
    void deleteRemise(@PathVariable Long id);
}
