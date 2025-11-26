package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.ClassePersonnaliseeCandidatController;
import net.atos.alif.dto.ClassePersonnaliseeCandidatDTO;
import net.atos.alif.services.ClassePersonnaliseeCandidatService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class ClassePersonnaliseeCandidatControllerImpl implements ClassePersonnaliseeCandidatController {


    private final ClassePersonnaliseeCandidatService classePersonnaliseeCandidatService;

    @Override
    public ResponseEntity<ClassePersonnaliseeCandidatDTO> createClassePersonnaliseeCandidat(ClassePersonnaliseeCandidatDTO classePersonnaliseeCandidatDTO) throws Exception {
        log.debug("REST request to create a ClassePersonnaliseeCandidatDTO object : {} ", classePersonnaliseeCandidatDTO);
        ClassePersonnaliseeCandidatDTO aClassePersonnaliseeCandidatDTO = classePersonnaliseeCandidatService.createClassePersonnaliseeCandidat(classePersonnaliseeCandidatDTO);
        return new ResponseEntity<>(aClassePersonnaliseeCandidatDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ClassePersonnaliseeCandidatDTO> updateClassePersonnaliseeCandidat(ClassePersonnaliseeCandidatDTO classePersonnaliseeCandidatDTO) throws Exception {
        log.debug("REST request to update the ClassePersonnaliseeCandidatDTO object : {} ", classePersonnaliseeCandidatDTO);
        ClassePersonnaliseeCandidatDTO aClassePersonnaliseeCandidatDTO = classePersonnaliseeCandidatService.updateClassePersonnaliseeCandidat(classePersonnaliseeCandidatDTO);
        return new ResponseEntity<>(aClassePersonnaliseeCandidatDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<ClassePersonnaliseeCandidatDTO>> findAllClassePersonnaliseeCandidats() {
        log.debug("findClassePersonnaliseeCandidatDTOAlls() - REST request to get ALL ClassePersonnaliseeCandidatDTOs ");
        List<ClassePersonnaliseeCandidatDTO> aClassePersonnaliseeCandidatDTOS = classePersonnaliseeCandidatService.findAllClassePersonnaliseeCandidats();
        return new ResponseEntity<>(aClassePersonnaliseeCandidatDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ClassePersonnaliseeCandidatDTO> findClassePersonnaliseeCandidatById(Long id) {
        log.debug("findClassePersonnaliseeCandidatDTOById() - REST request to get ClassePersonnaliseeCandidatDTO with id: {}", id);
        ClassePersonnaliseeCandidatDTO aClassePersonnaliseeCandidatDTO = classePersonnaliseeCandidatService.findClassePersonnaliseeCandidatById(id);
        return new ResponseEntity<>(aClassePersonnaliseeCandidatDTO, HttpStatus.OK);
    }

    @Override
    public void deleteClassePersonnaliseeCandidat(Long id) {
        log.debug("deleteClassePersonnaliseeCandidatDTO() - REST request to delete ClassePersonnaliseeCandidatDTO with id: {}", id);
        classePersonnaliseeCandidatService.deleteClassePersonnaliseeCandidat(id);
    }

    @Override
    public ResponseEntity<List<ClassePersonnaliseeCandidatDTO>> getClassesPersonnaliseesByCandidat(Long personneId) {
        try {
            List<ClassePersonnaliseeCandidatDTO> classes =
                    classePersonnaliseeCandidatService.getClassesPersonnaliseesByPersonne(personneId);
            return ResponseEntity.ok(classes);
        } catch (Exception e) {
            log.error("Erreur lors de la récupération des classes personnalisées de la personne {}", personneId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}
