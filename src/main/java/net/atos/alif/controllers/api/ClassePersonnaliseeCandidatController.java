package net.atos.alif.controllers.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.atos.alif.dto.ClassePersonnaliseeCandidatDTO;

import java.util.List;
import static net.atos.alif.utils.Constants.APP_API_ROOT;

@CrossOrigin(origins = "http://localhost:4200/")
public interface ClassePersonnaliseeCandidatController {

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Create ClassePersonnaliseeCandidatDTO", description = "Create a new ClassePersonnaliseeCandidatDTO", tags = "ClassePersonnaliseeCandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Created ClassePersonnaliseeCandidatDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClassePersonnaliseeCandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping(value = APP_API_ROOT + "/classePersonnaliseeCandidat")
    ResponseEntity<ClassePersonnaliseeCandidatDTO> createClassePersonnaliseeCandidat(@RequestBody ClassePersonnaliseeCandidatDTO classePersonnaliseeCandidatDTO) throws Exception;

    /**
     *
     * */
    @Operation(summary = "Update ClassePersonnaliseeCandidatDTO", description = "Update a ClassePersonnaliseeCandidatDTO with new values", tags = "ClassePersonnaliseeCandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Update a ClassePersonnaliseeCandidatDTO with new values", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClassePersonnaliseeCandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PutMapping(value = APP_API_ROOT + "/classePersonnaliseeCandidat")
    ResponseEntity<ClassePersonnaliseeCandidatDTO> updateClassePersonnaliseeCandidat(@RequestBody ClassePersonnaliseeCandidatDTO classePersonnaliseeCandidatDTO) throws Exception;

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get all ClassePersonnaliseeCandidatDTOs", description = "Get a list of ClassePersonnaliseeCandidatDTOs", tags = "ClassePersonnaliseeCandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a list of ClassePersonnaliseeCandidatDTO", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClassePersonnaliseeCandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ClassePersonnaliseeCandidatDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/classePersonnaliseeCandidat")
    ResponseEntity<List<ClassePersonnaliseeCandidatDTO>> findAllClassePersonnaliseeCandidats();

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Get a ClassePersonnaliseeCandidatDTO", description = "Get a ClassePersonnaliseeCandidatDTO with a given id", tags = "ClassePersonnaliseeCandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Get a ClassePersonnaliseeCandidatDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClassePersonnaliseeCandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ClassePersonnaliseeCandidatDTO Not Found", content = @Content())
    })
    @GetMapping(value = APP_API_ROOT + "/classePersonnaliseeCandidat/{id}")
    ResponseEntity<ClassePersonnaliseeCandidatDTO> findClassePersonnaliseeCandidatById(@PathVariable  Long id);

    /**
     * @Operation On précise le résumé et la description de l'opération
     * @Responses Puis on spécifie les réponses possibles que le point de terminaison de l'API peut renvoyer
     * y compris le code d'état HTTP et une description de chaque réponse.
     * @ApiResponse on précise le code d'état HTTP et une description de la réponse possible que le point de terminaison de l'API peut renvoyer.
     * */
    @Operation(summary = "Delete a ClassePersonnaliseeCandidatDTO", description = "Delete a ClassePersonnaliseeCandidatDTO with a given id", tags = "ClassePersonnaliseeCandidatDTOs")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Delete a ClassePersonnaliseeCandidatDTO with a given id", content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ClassePersonnaliseeCandidatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "ClassePersonnaliseeCandidatDTO Not Found", content = @Content())
    })
    @DeleteMapping(value = APP_API_ROOT + "/classePersonnaliseeCandidat/{id}")
    void deleteClassePersonnaliseeCandidat(@PathVariable Long id);

    @Operation(summary = "Récupérer les classes personnalisées d'un candidat",
            description = "Récupère toutes les classes personnalisées associées à un candidat via son personneId")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des classes personnalisées récupérée avec succès"),
            @ApiResponse(responseCode = "404", description = "Candidat non trouvé"),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur")
    })
    @GetMapping(value = APP_API_ROOT + "/personne/{personneId}")
    ResponseEntity<List<ClassePersonnaliseeCandidatDTO>> getClassesPersonnaliseesByCandidat(
            @Parameter(description = "ID de la personne (candidat)", required = true, example = "1")
            @PathVariable Long personneId);
}
