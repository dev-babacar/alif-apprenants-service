package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.RemiseSpecifiqueController;
import net.atos.alif.dto.RemiseSpecifiqueDTO;
import net.atos.alif.services.RemiseSpecifiqueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class RemiseSpecifiqueControllerImpl implements RemiseSpecifiqueController {

    private final RemiseSpecifiqueService remiseSpecifiqueService;

    @Override
    public ResponseEntity<RemiseSpecifiqueDTO> createRemiseSpecifique(RemiseSpecifiqueDTO remiseSpecifiqueDTO) throws Exception {
        log.debug("REST request to create a RemiseSpecifiqueDTO object : {} ", remiseSpecifiqueDTO);
        RemiseSpecifiqueDTO aRemiseSpecifiqueDTO = remiseSpecifiqueService.createRemiseSpecifique(remiseSpecifiqueDTO);
        return new ResponseEntity<>(aRemiseSpecifiqueDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<RemiseSpecifiqueDTO> updateRemiseSpecifique(RemiseSpecifiqueDTO remiseSpecifiqueDTO) throws Exception {
        log.debug("REST request to update the RemiseSpecifiqueDTO object : {} ", remiseSpecifiqueDTO);
        RemiseSpecifiqueDTO aRemiseSpecifiqueDTO = remiseSpecifiqueService.updateRemiseSpecifique(remiseSpecifiqueDTO);
        return new ResponseEntity<>(aRemiseSpecifiqueDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<RemiseSpecifiqueDTO>> findAllRemiseSpecifiques() {
        log.debug("findRemiseSpecifiqueDTOAlls() - REST request to get ALL RemiseSpecifiqueDTOs ");
        List<RemiseSpecifiqueDTO> aRemiseSpecifiqueDTOS = remiseSpecifiqueService.findAllRemiseSpecifiques();
        return new ResponseEntity<>(aRemiseSpecifiqueDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<RemiseSpecifiqueDTO> findRemiseSpecifiqueById(Long id) {
        log.debug("findRemiseSpecifiqueDTOById() - REST request to get RemiseSpecifiqueDTO with id: {}", id);
        RemiseSpecifiqueDTO aRemiseSpecifiqueDTO = remiseSpecifiqueService.findRemiseSpecifiqueById(id);
        return new ResponseEntity<>(aRemiseSpecifiqueDTO, HttpStatus.OK);
    }

    @Override
    public void deleteRemiseSpecifique(Long id) {
        log.debug("deleteRemiseSpecifiqueDTO() - REST request to delete RemiseSpecifiqueDTO with id: {}", id);
        remiseSpecifiqueService.deleteRemiseSpecifique(id);
    }
}
