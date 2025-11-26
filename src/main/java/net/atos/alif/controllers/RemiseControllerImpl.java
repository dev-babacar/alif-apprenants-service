package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.RemiseController;
import net.atos.alif.dto.RemiseDTO;
import net.atos.alif.services.RemiseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class RemiseControllerImpl implements RemiseController {

    private final RemiseService remiseService;

    @Override
    public ResponseEntity<RemiseDTO> createRemise(RemiseDTO remiseDTO) throws Exception {
        log.debug("REST request to create a RemiseDTO object : {} ", remiseDTO);
        RemiseDTO aRemiseDTO = remiseService.createRemise(remiseDTO);
        return new ResponseEntity<>(aRemiseDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<RemiseDTO> updateRemise(RemiseDTO remiseDTO) throws Exception {
        log.debug("REST request to update the RemiseDTO object : {} ", remiseDTO);
        RemiseDTO aRemiseDTO = remiseService.updateRemise(remiseDTO);
        return new ResponseEntity<>(aRemiseDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<RemiseDTO>> findAllRemises() {
        log.debug("findRemiseDTOAlls() - REST request to get ALL RemiseDTOs ");
        List<RemiseDTO> aRemiseDTOS = remiseService.findAllRemises();
        return new ResponseEntity<>(aRemiseDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<RemiseDTO> findRemiseById(Long id) {
        log.debug("findRemiseDTOById() - REST request to get RemiseDTO with id: {}", id);
        RemiseDTO aRemiseDTO = remiseService.findRemiseById(id);
        return new ResponseEntity<>(aRemiseDTO, HttpStatus.OK);
    }

    @Override
    public void deleteRemise(Long id) {
        log.debug("deleteRemiseDTO() - REST request to delete RemiseDTO with id: {}", id);
        remiseService.deleteRemise(id);
    }
}
