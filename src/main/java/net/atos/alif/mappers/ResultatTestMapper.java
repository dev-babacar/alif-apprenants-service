package net.atos.alif.mappers;

import net.atos.alif.dto.ResultatTestDTO;
import net.atos.alif.entities.ResultatTestEntity;
import org.mapstruct.Mapper;

/**
 * A interface that ResultatTestMapper
 */
@Mapper(componentModel = "spring")
public interface ResultatTestMapper {

	/**
	 * Convert a ResultatTestDTO object to a ResultatTestEntity one
 	 */
    ResultatTestEntity toEntity(ResultatTestDTO resultatTestDTO);

	/**
	 * Convert a ResultatTestEntity object to a ResultatTestDTO one
 	 */
    ResultatTestDTO fromEntity(ResultatTestEntity resultatTestEntity);

}
