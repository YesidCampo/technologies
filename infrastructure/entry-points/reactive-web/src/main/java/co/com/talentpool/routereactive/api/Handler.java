package co.com.talentpool.routereactive.api;

import co.com.talentpool.routereactive.api.dtos.request.CapacityRequest;
import co.com.talentpool.routereactive.api.dtos.request.CapacityTechnologyRequest;
import co.com.talentpool.routereactive.api.dtos.request.TechnologyRequest;
import co.com.talentpool.routereactive.api.dtos.response.BaseResponse;
import co.com.talentpool.routereactive.api.dtos.response.CapacityTechnologyResponse;
import co.com.talentpool.routereactive.api.dtos.response.TechnologyResponse;
import co.com.talentpool.routereactive.api.mapper.CapacityTechnologyMapper;
import co.com.talentpool.routereactive.api.mapper.TechnologyMapper;
import co.com.talentpool.routereactive.model.capacitytechnology.CapacityTechnology;
import co.com.talentpool.routereactive.usecase.capacitytechnology.CapacityTechnologyUseCase;
import co.com.talentpool.routereactive.usecase.capacitytechnology.dto.CapacityResponse;
import co.com.talentpool.routereactive.usecase.technology.TechnologyUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class Handler {

    private final TechnologyUseCase technologyUseCase;
    private final TechnologyMapper technologyMapper;
    private final CapacityTechnologyUseCase capacityTechnologyUseCase;
    private final CapacityTechnologyMapper capacityTechnologyMapper;

    public Mono<ServerResponse> saveTecnology(ServerRequest request) {
        return request.bodyToMono(TechnologyRequest.class)
                .map(technologyMapper::toDomain)
                .flatMap(technologyUseCase::save)
                .map(technologyMapper::toResponse)
                .flatMap(tecnology -> {
                    BaseResponse<TechnologyResponse> body = BaseResponse.<TechnologyResponse>builder()
                            .status(200)
                            .message("Success")
                            .path(request.path())
                            .timestamp(LocalDateTime.now())
                            .data(tecnology)
                            .build();
                    return ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(body);
                });
    }

    public Mono<ServerResponse> getTechnologyById(ServerRequest request) {
        String idTecnology = request.pathVariable("id");

        return Mono.fromCallable(() -> Long.parseLong(idTecnology))
                .onErrorMap(NumberFormatException.class,
                        ex -> new IllegalArgumentException("Invalid technology ID format"))
                .flatMap(technologyUseCase::findById)
                .map(technologyMapper::toResponse)
                .flatMap(tecnology -> {
                    BaseResponse<TechnologyResponse> body = BaseResponse.<TechnologyResponse>builder()
                            .status(200)
                            .message("Technology found successfully")
                            .path(request.path())
                            .timestamp(LocalDateTime.now())
                            .data(tecnology)
                            .build();
                    return ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(body);
                });
    }

    public Mono<ServerResponse> saveCapacityTechnology(ServerRequest request) {
        return request.bodyToMono(CapacityRequest.class)
                .flatMapMany(capacityRequest -> {
                    List<CapacityTechnology> domainList = buildCapacityTechnologyList(
                            capacityRequest.getId(),
                            capacityRequest.getTechnologies()
                    );
                    return capacityTechnologyUseCase.saveAll(domainList);
                })
                .map(capacityTechnologyMapper::toResponse)
                .collectList()
                .flatMap(responses -> {
                    BaseResponse<List<CapacityTechnologyResponse>> body = BaseResponse.<List<CapacityTechnologyResponse>>builder()
                            .status(200)
                            .message("Capacity by technology saved successfully")
                            .path(request.path())
                            .timestamp(LocalDateTime.now())
                            .data(responses)
                            .build();
                    return ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(body);
                });
    }

    private List<CapacityTechnology> buildCapacityTechnologyList(Long capacityId, Set<Long> technologyIds) {
        return technologyIds.stream()
                .map(techId -> new CapacityTechnologyRequest(capacityId, techId))
                .map(capacityTechnologyMapper::toDomain)
                .toList();
    }

    public Mono<ServerResponse> getCapacityTechnologiesByCapacityId(ServerRequest request) {
        String idCapacity = request.pathVariable("id");
        return Mono.fromCallable(() -> Long.parseLong(idCapacity))
                .onErrorMap(NumberFormatException.class,
                        ex -> new IllegalArgumentException("Invalid capacity ID format"))
                .flatMap(capacityTechnologyUseCase::getByCapacityId)
                .flatMap(capacityResponse -> {
                    BaseResponse<CapacityResponse> body = BaseResponse.<CapacityResponse>builder()
                            .status(200)
                            .message("Capacity technologies retrieved successfully")
                            .path(request.path())
                            .timestamp(LocalDateTime.now())
                            .data(capacityResponse)
                            .build();
                    return ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(body);
                });
    }

}
