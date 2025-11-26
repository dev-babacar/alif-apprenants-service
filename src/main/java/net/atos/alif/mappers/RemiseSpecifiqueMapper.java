package net.atos.alif.mappers;

import net.atos.alif.dto.RemiseSpecifiqueDTO;
import net.atos.alif.entities.RemiseSpecifiqueEntity;
import org.mapstruct.Mapper;

/**
 * A interface that RemiseSpecifiqueMapper
 */
@Mapper(componentModel = "spring")
public interface RemiseSpecifiqueMapper {

	/**
	 * Convert a RemiseSpecifiqueDTO object to a RemiseSpecifiqueEntity one
 	 */
    RemiseSpecifiqueEntity toEntity(RemiseSpecifiqueDTO remiseSpecifiqueDTO);

	/**
	 * Convert a RemiseSpecifiqueEntity object to a RemiseSpecifiqueDTO one
 	 */
    RemiseSpecifiqueDTO fromEntity(RemiseSpecifiqueEntity remiseSpecifiqueEntity);

}
