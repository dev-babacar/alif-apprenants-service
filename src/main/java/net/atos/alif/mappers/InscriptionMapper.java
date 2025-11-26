package net.atos.alif.mappers;

import net.atos.alif.dto.InscriptionDTO;
import net.atos.alif.entities.InscriptionEntity;
import org.mapstruct.Mapper;

/**
 * A interface that InscriptionMapper
 */
@Mapper(componentModel = "spring")
public interface InscriptionMapper {

	/**
	 * Convert a InscriptionDTO object to a InscriptionEntity one
 	 */
    InscriptionEntity toEntity(InscriptionDTO inscriptionDTO);

	/**
	 * Convert a InscriptionEntity object to a InscriptionDTO one
 	 */
    InscriptionDTO fromEntity(InscriptionEntity inscriptionEntity);

}
