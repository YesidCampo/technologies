package co.com.talentpool.routereactive.usecase.capacitytechnology;

import co.com.talentpool.routereactive.model.capacitytechnology.CapacityTechnology;
import co.com.talentpool.routereactive.model.capacitytechnology.gateways.CapacityTechnologyRepository;
import co.com.talentpool.routereactive.model.technology.Technology;
import co.com.talentpool.routereactive.model.technology.gateways.TechnologyRepository;
import co.com.talentpool.routereactive.usecase.capacitytechnology.enums.CapacityTechnologyError;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CapacityTechnologyUseCaseTest {

    @Mock
    CapacityTechnologyRepository repository;

    @Mock
    TechnologyRepository technologyRepository;

    @InjectMocks
    CapacityTechnologyUseCase useCase;

    @Test
    void saveAll_ok_whenValidAndUnique() {
        CapacityTechnology ct = CapacityTechnology.builder().capacityId(1L).technologyId(2L).build();
        List<CapacityTechnology> list = Collections.singletonList(ct);

        when(repository.findByCapacityIdAndTechnologyId(1L, 2L)).thenReturn(Mono.empty());
        when(repository.save(any(CapacityTechnology.class))).thenReturn(Mono.just(ct));

        StepVerifier.create(useCase.saveAll(list))
                .expectNext(ct)
                .verifyComplete();
    }

    @Test
    void saveAll_error_whenAlreadyExists() {
        CapacityTechnology ct = CapacityTechnology.builder().capacityId(1L).technologyId(2L).build();
        List<CapacityTechnology> list = Collections.singletonList(ct);

        when(repository.findByCapacityIdAndTechnologyId(1L, 2L)).thenReturn(Mono.just(ct));

        StepVerifier.create(useCase.saveAll(list))
                .expectErrorMatches(throwable ->
                        throwable instanceof IllegalArgumentException &&
                                throwable.getMessage().contains(CapacityTechnologyError.CAPACITY_AND_TECHNOLOGY_EXISTS.getMessage())
                )
                .verify();
    }

    @Test
    void getByCapacityId_ok() {
        Long id = 1L;
        CapacityTechnology ct = CapacityTechnology.builder().capacityId(id).technologyId(2L).build();
        List<CapacityTechnology> ctList = List.of(ct);

        Technology tech = Technology.builder().id(2L).name("Java").build();

        when(repository.findByCapacityId(id)).thenReturn(Mono.just(ctList));
        when(technologyRepository.findById(2L)).thenReturn(Mono.just(tech));

        StepVerifier.create(useCase.getByCapacityId(id))
                .expectNextMatches(response ->
                        response.getIdCapacity().equals(id) &&
                                response.getTechnologies().stream().anyMatch(t -> t.getId().equals(2L) && t.getName().equals("Java"))
                )
                .verifyComplete();
    }

    @Test
    void getByCapacityId_error_invalidId() {
        StepVerifier.create(useCase.getByCapacityId(0L))
                .expectErrorMatches(e -> e instanceof IllegalArgumentException &&
                        e.getMessage().equals(CapacityTechnologyError.INVALID_ID.getMessage()))
                .verify();
    }

    @Test
    void getByCapacityId_error_notFound() {
        Long id = 1L;
        when(repository.findByCapacityId(id)).thenReturn(Mono.just(List.of()));

        StepVerifier.create(useCase.getByCapacityId(id))
                .expectErrorMatches(e -> e instanceof IllegalArgumentException &&
                        e.getMessage().equals(CapacityTechnologyError.NOT_FOUND.getMessage()))
                .verify();
    }



}