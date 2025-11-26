package net.atos.alif.mappers;

import net.atos.alif.dto.RemiseDTO;
import net.atos.alif.entities.RemiseEntity;
import org.mapstruct.Mapper;

/**
 * A interface that RemiseMapper
 */
@Mapper(componentModel = "spring")
public interface RemiseMapper {

	/**
	 * Convert a RemiseDTO object to a RemiseEntity one
 	 */
    RemiseEntity toEntity(RemiseDTO remiseDTO);

	/**
	 * Convert a RemiseEntity object to a RemiseDTO one
 	 */
    RemiseDTO fromEntity(RemiseEntity remiseEntity);

}
