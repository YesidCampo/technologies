package co.com.talentpool.routereactive.usecase.technology;

import co.com.talentpool.routereactive.model.technology.Technology;
import co.com.talentpool.routereactive.model.technology.gateways.TechnologyRepository;
import co.com.talentpool.routereactive.usecase.technology.enums.TechnologyError;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TechnologyUseCaseTest {
    @Mock
    TechnologyRepository repository;

    @InjectMocks
    TechnologyUseCase useCase;

    @Test
    void save_ok_whenValidAndUnique() {
        Technology tecnology = Technology.builder().name("Rust").description("Systems").build();
        when(repository.findByName("Rust")).thenReturn(Mono.empty());
        when(repository.save(any(Technology.class))).thenAnswer(inv -> Mono.just(inv.getArgument(0)));

        StepVerifier.create(useCase.save(tecnology))
                .assertNext(saved -> {
                    assert saved.getName().equals("Rust");
                    assert saved.getDescription().equals("Systems");
                })
                .verifyComplete();

        verify(repository).findByName("Rust");
        verify(repository).save(any(Technology.class));
    }

    @Test
    void save_error_whenNameAlreadyExists() {
        Technology tecnology = Technology.builder().name("Java").description("desc").build();
        when(repository.findByName("Java")).thenReturn(Mono.just(Technology.builder().id(1L).name("Java").description("existing").build()));

        StepVerifier.create(useCase.save(tecnology))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && TechnologyError.NAME_ALREADY_EXISTS.getMessage().equals(ex.getMessage()))
                .verify();

        verify(repository).findByName("Java");
        verify(repository, never()).save(any());
    }

    @Test
    void save_error_whenValidatorFails_blankName() {
        Technology tecnology = Technology.builder().name(" ").description("desc").build();

        StepVerifier.create(useCase.save(tecnology))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && TechnologyError.NAME_REQUIRED.getMessage().equals(ex.getMessage()))
                .verify();

        verify(repository, never()).findByName(any());
        verify(repository, never()).save(any());
    }


    @Test
    void save_error_whenSaveFails_propagates() {
        Technology tecnology = Technology.builder().name("Elixir").description("BEAM").build();
        when(repository.findByName("Elixir")).thenReturn(Mono.empty());
        when(repository.save(any(Technology.class))).thenReturn(Mono.error(new IllegalStateException("save failed")));

        StepVerifier.create(useCase.save(tecnology))
                .expectErrorMatches(ex -> ex instanceof IllegalStateException && ex.getMessage().equals("save failed"))
                .verify();

        verify(repository).findByName("Elixir");
        verify(repository).save(any(Technology.class));
    }

    @Test
    void findById_ok_whenTecnologyExists() {
        Long id = 1L;
        Technology expectedTecnology = Technology.builder()
                .id(id)
                .name("Spring Boot")
                .description("Java framework for building applications")
                .build();

        when(repository.findById(id)).thenReturn(Mono.just(expectedTecnology));

        StepVerifier.create(useCase.findById(id))
                .assertNext(tecnology -> {
                    assert tecnology.getId().equals(id);
                    assert tecnology.getName().equals("Spring Boot");
                    assert tecnology.getDescription().equals("Java framework for building applications");
                })
                .verifyComplete();

        verify(repository).findById(id);
    }

    @Test
    void findById_error_whenTecnologyNotFound() {
        Long id = 999L;

        when(repository.findById(id)).thenReturn(Mono.empty());

        StepVerifier.create(useCase.findById(id))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && TechnologyError.NOT_FOUND.getMessage().equals(ex.getMessage()))
                .verify();

        verify(repository).findById(id);
    }

    @Test
    void findById_error_whenIdIsNull() {
        StepVerifier.create(useCase.findById(null))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && TechnologyError.INVALID_ID.getMessage().equals(ex.getMessage()))
                .verify();

        verify(repository, never()).findById(any());
    }

    @Test
    void findById_error_whenIdIsZero() {
        StepVerifier.create(useCase.findById(0L))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && TechnologyError.INVALID_ID.getMessage().equals(ex.getMessage()))
                .verify();

        verify(repository, never()).findById(any());
    }

    @Test
    void findById_error_whenIdIsNegative() {
        StepVerifier.create(useCase.findById(-1L))
                .expectErrorMatches(ex -> ex instanceof IllegalArgumentException
                        && TechnologyError.INVALID_ID.getMessage().equals(ex.getMessage()))
                .verify();

        verify(repository, never()).findById(any());
    }

    @Test
    void findById_error_whenRepositoryFails() {
        Long id = 1L;
        RuntimeException repositoryError = new RuntimeException("Database connection failed");

        when(repository.findById(id)).thenReturn(Mono.error(repositoryError));

        StepVerifier.create(useCase.findById(id))
                .expectError(RuntimeException.class)
                .verify();

        verify(repository).findById(id);
    }
}