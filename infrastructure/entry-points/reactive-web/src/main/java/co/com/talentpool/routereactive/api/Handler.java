package co.com.talentpool.routereactive.api;

import co.com.talentpool.routereactive.api.dtos.request.TechnologyRequest;
import co.com.talentpool.routereactive.api.dtos.response.BaseResponse;
import co.com.talentpool.routereactive.api.dtos.response.TechnologyResponse;
import co.com.talentpool.routereactive.api.mapper.TechnologyMapper;
import co.com.talentpool.routereactive.usecase.technology.TechnologyUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class Handler {

    private final TechnologyUseCase tecnologyUseCase;
    private final TechnologyMapper mapper;

    public Mono<ServerResponse> saveTecnology(ServerRequest request) {
        return request.bodyToMono(TechnologyRequest.class)
                .map(mapper::toDomain)
                .flatMap(tecnologyUseCase::save)
                .map(mapper::toResponse)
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
}
