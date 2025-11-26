package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.ClassePersonnaliseeController;
import net.atos.alif.dto.ClassePersonnaliseeDTO;
import net.atos.alif.services.ClassePersonnaliseeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class ClassePersonnaliseeControllerImpl implements ClassePersonnaliseeController {

    private final ClassePersonnaliseeService classePersonnaliseeService;

    @Override
    public ResponseEntity<ClassePersonnaliseeDTO> createClassePersonnalisee(ClassePersonnaliseeDTO classePersonnaliseeDTO) throws Exception {
        log.debug("REST request to create a ClassePersonnaliseeDTO object : {} ", classePersonnaliseeDTO);
        ClassePersonnaliseeDTO aClassePersonnaliseeDTO = classePersonnaliseeService.createClassePersonnalisee(classePersonnaliseeDTO);
        return new ResponseEntity<>(aClassePersonnaliseeDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ClassePersonnaliseeDTO> updateClassePersonnalisee(ClassePersonnaliseeDTO classePersonnaliseeDTO) throws Exception {
        log.debug("REST request to update the ClassePersonnaliseeDTO object : {} ", classePersonnaliseeDTO);
        ClassePersonnaliseeDTO aClassePersonnaliseeDTO = classePersonnaliseeService.updateClassePersonnalisee(classePersonnaliseeDTO);
        return new ResponseEntity<>(aClassePersonnaliseeDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<ClassePersonnaliseeDTO>> findAllClassePersonnalisees() {
        log.debug("findClassePersonnaliseeDTOAlls() - REST request to get ALL ClassePersonnaliseeDTOs ");
        List<ClassePersonnaliseeDTO> aClassePersonnaliseeDTOS = classePersonnaliseeService.findAllClassePersonnalisees();
        return new ResponseEntity<>(aClassePersonnaliseeDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ClassePersonnaliseeDTO> findClassePersonnaliseeById(Long id) {
        log.debug("findClassePersonnaliseeDTOById() - REST request to get ClassePersonnaliseeDTO with id: {}", id);
        ClassePersonnaliseeDTO aClassePersonnaliseeDTO = classePersonnaliseeService.findClassePersonnaliseeById(id);
        return new ResponseEntity<>(aClassePersonnaliseeDTO, HttpStatus.OK);
    }

    @Override
    public void deleteClassePersonnalisee(Long id) {
        log.debug("deleteClassePersonnaliseeDTO() - REST request to delete ClassePersonnaliseeDTO with id: {}", id);
        classePersonnaliseeService.deleteClassePersonnalisee(id);
    }
}
