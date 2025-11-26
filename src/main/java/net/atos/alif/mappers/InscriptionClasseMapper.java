package net.atos.alif.mappers;

import net.atos.alif.dto.InscriptionClasseDTO;
import net.atos.alif.entities.InscriptionClasseEntity;
import org.mapstruct.Mapper;

/**
 * A interface that InscriptionClasseMapper
 */
@Mapper(componentModel = "spring")
public interface InscriptionClasseMapper {

	/**
	 * Convert a InscriptionClasseDTO object to a InscriptionClasseEntity one
 	 */
    InscriptionClasseEntity toEntity(InscriptionClasseDTO inscriptionClasseDTO);

	/**
	 * Convert a InscriptionClasseEntity object to a InscriptionClasseDTO one
 	 */
    InscriptionClasseDTO fromEntity(InscriptionClasseEntity inscriptionClasseEntity);

}
