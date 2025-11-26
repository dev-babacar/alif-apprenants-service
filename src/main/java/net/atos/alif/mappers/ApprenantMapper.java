package net.atos.alif.mappers;

import net.atos.alif.dto.ApprenantDTO;
import net.atos.alif.entities.ApprenantEntity;
import org.mapstruct.Mapper;

/**
 * A interface that ApprenantMapper
 */
@Mapper(componentModel = "spring")
public interface ApprenantMapper {

	/**
	 * Convert a ApprenantDTO object to a ApprenantEntity one
 	 */
    ApprenantEntity toEntity(ApprenantDTO apprenantDTO);

	/**
	 * Convert a ApprenantEntity object to a ApprenantDTO one
 	 */
    ApprenantDTO fromEntity(ApprenantEntity apprenantEntity);

}
