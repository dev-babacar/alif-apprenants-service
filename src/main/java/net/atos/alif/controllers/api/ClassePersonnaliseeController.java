package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.ClassePersonnaliseeDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface ClassePersonnaliseeController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create ClassePersonnaliseeDTO", description = "Create a new ClassePersonnaliseeDTO", tags = "ClassePersonnaliseeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created ClassePersonnaliseeDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClassePersonnaliseeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/classePersonnalisee")
    ResponseEntity<ClassePersonnaliseeDTO> createClassePersonnalisee(@RequestBody ClassePersonnaliseeDTO classePersonnaliseeDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update ClassePersonnaliseeDTO", description = "Update a ClassePersonnaliseeDTO with new values", tags = "ClassePersonnaliseeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a ClassePersonnaliseeDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClassePersonnaliseeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/classePersonnalisee")
    ResponseEntity<ClassePersonnaliseeDTO> updateClassePersonnalisee(@RequestBody ClassePersonnaliseeDTO classePersonnaliseeDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all ClassePersonnaliseeDTOs", description = "Get a list of ClassePersonnaliseeDTOs", tags = "ClassePersonnaliseeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of ClassePersonnaliseeDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClassePersonnaliseeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ClassePersonnaliseeDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/classePersonnalisee")
    ResponseEntity<List<ClassePersonnaliseeDTO>> findAllClassePersonnalisees();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a ClassePersonnaliseeDTO", description = "Get a ClassePersonnaliseeDTO with a given id", tags = "ClassePersonnaliseeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a ClassePersonnaliseeDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClassePersonnaliseeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ClassePersonnaliseeDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/classePersonnalisee/{id}")
    ResponseEntity<ClassePersonnaliseeDTO> findClassePersonnaliseeById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a ClassePersonnaliseeDTO", description = "Delete a ClassePersonnaliseeDTO with a given id", tags = "ClassePersonnaliseeDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a ClassePersonnaliseeDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClassePersonnaliseeDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ClassePersonnaliseeDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/classePersonnalisee/{id}")
    void deleteClassePersonnalisee(@PathVariable Long id);
}
