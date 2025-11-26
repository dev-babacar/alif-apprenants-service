package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.ResultatTestController;
import net.atos.alif.dto.ResultatTestDTO;
import net.atos.alif.services.ResultatTestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class ResultatTestControllerImpl implements ResultatTestController {

    private final ResultatTestService resultatTestService;

    @Override
    public ResponseEntity<ResultatTestDTO> createResultatTest(ResultatTestDTO resultatTestDTO) throws Exception {
        log.debug("REST request to create a ResultatTestDTO object : {} ", resultatTestDTO);
        ResultatTestDTO aResultatTestDTO = resultatTestService.createResultatTest(resultatTestDTO);
        return new ResponseEntity<>(aResultatTestDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ResultatTestDTO> updateResultatTest(ResultatTestDTO resultatTestDTO) throws Exception {
        log.debug("REST request to update the ResultatTestDTO object : {} ", resultatTestDTO);
        ResultatTestDTO aResultatTestDTO = resultatTestService.updateResultatTest(resultatTestDTO);
        return new ResponseEntity<>(aResultatTestDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<ResultatTestDTO>> findAllResultatTests() {
        log.debug("findResultatTestDTOAlls() - REST request to get ALL ResultatTestDTOs ");
        List<ResultatTestDTO> aResultatTestDTOS = resultatTestService.findAllResultatTests();
        return new ResponseEntity<>(aResultatTestDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResultatTestDTO> findResultatTestById(Long id) {
        log.debug("findResultatTestDTOById() - REST request to get ResultatTestDTO with id: {}", id);
        ResultatTestDTO aResultatTestDTO = resultatTestService.findResultatTestById(id);
        return new ResponseEntity<>(aResultatTestDTO, HttpStatus.OK);
    }

    @Override
    public void deleteResultatTest(Long id) {
        log.debug("deleteResultatTestDTO() - REST request to delete ResultatTestDTO with id: {}", id);
        resultatTestService.deleteResultatTest(id);
    }
}
