package co.com.talentpool.routereactive.api.mapper;

import co.com.talentpool.routereactive.api.dtos.request.TechnologyRequest;
import co.com.talentpool.routereactive.api.dtos.response.TechnologyResponse;
import co.com.talentpool.routereactive.model.technology.Technology;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface TechnologyMapper {

    @Mapping(target = "id", ignore = true)
    Technology toDomain(TechnologyRequest request);

    TechnologyResponse toResponse(Technology domain);
}
