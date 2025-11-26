package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.SeancePersonnaliseeController;
import net.atos.alif.dto.SeancePersonnaliseeDTO;
import net.atos.alif.services.SeancePersonnaliseeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class SeancePersonnaliseeControllerImpl implements SeancePersonnaliseeController {

    private final SeancePersonnaliseeService seancePersonnaliseeService;

    @Override
    public ResponseEntity<SeancePersonnaliseeDTO> createSeancePersonnalisee(SeancePersonnaliseeDTO seancePersonnaliseeDTO) throws Exception {
        log.debug("REST request to create a SeancePersonnaliseeDTO object : {} ", seancePersonnaliseeDTO);
        SeancePersonnaliseeDTO aSeancePersonnaliseeDTO = seancePersonnaliseeService.createSeancePersonnalisee(seancePersonnaliseeDTO);
        return new ResponseEntity<>(aSeancePersonnaliseeDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<SeancePersonnaliseeDTO> updateSeancePersonnalisee(SeancePersonnaliseeDTO seancePersonnaliseeDTO) throws Exception {
        log.debug("REST request to update the SeancePersonnaliseeDTO object : {} ", seancePersonnaliseeDTO);
        SeancePersonnaliseeDTO aSeancePersonnaliseeDTO = seancePersonnaliseeService.updateSeancePersonnalisee(seancePersonnaliseeDTO);
        return new ResponseEntity<>(aSeancePersonnaliseeDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<SeancePersonnaliseeDTO>> findAllSeancePersonnalisees() {
        log.debug("findSeancePersonnaliseeDTOAlls() - REST request to get ALL SeancePersonnaliseeDTOs ");
        List<SeancePersonnaliseeDTO> aSeancePersonnaliseeDTOS = seancePersonnaliseeService.findAllSeancePersonnalisees();
        return new ResponseEntity<>(aSeancePersonnaliseeDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<SeancePersonnaliseeDTO> findSeancePersonnaliseeById(Long id) {
        log.debug("findSeancePersonnaliseeDTOById() - REST request to get SeancePersonnaliseeDTO with id: {}", id);
        SeancePersonnaliseeDTO aSeancePersonnaliseeDTO = seancePersonnaliseeService.findSeancePersonnaliseeById(id);
        return new ResponseEntity<>(aSeancePersonnaliseeDTO, HttpStatus.OK);
    }

    @Override
    public void deleteSeancePersonnalisee(Long id) {
        log.debug("deleteSeancePersonnaliseeDTO() - REST request to delete SeancePersonnaliseeDTO with id: {}", id);
        seancePersonnaliseeService.deleteSeancePersonnalisee(id);
    }
}
