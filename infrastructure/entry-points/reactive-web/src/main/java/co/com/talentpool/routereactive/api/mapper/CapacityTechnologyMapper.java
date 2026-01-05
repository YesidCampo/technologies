package co.com.talentpool.routereactive.api.mapper;

import co.com.talentpool.routereactive.api.dtos.request.CapacityTechnologyRequest;
import co.com.talentpool.routereactive.api.dtos.response.CapacityTechnologyResponse;
import co.com.talentpool.routereactive.model.capacitytechnology.CapacityTechnology;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CapacityTechnologyMapper {

    @Mapping(target = "id", ignore = true)
    CapacityTechnology toDomain(CapacityTechnologyRequest request);

    CapacityTechnologyResponse toResponse(CapacityTechnology domain);

}
