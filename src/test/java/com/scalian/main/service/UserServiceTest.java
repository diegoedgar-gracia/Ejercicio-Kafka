package com.scalian.main.service;

import com.scalian.main.domain.entities.User;
import com.scalian.main.repository.UserRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Unit tests for UserService")
class UserServiceTest {

    @Mock
    private UserRepository repository;

    @InjectMocks
    private UserService service;

    private AutoCloseable mocks;

    @BeforeEach
    void setup() {
        mocks = MockitoAnnotations.openMocks(this);
    }

    @AfterEach
    void teardown() throws Exception {
        mocks.close();
    }

    @Nested
    @DisplayName("create() method")
    class CreateUserTests {

        @ParameterizedTest(name = "when name is \"{0}\" should save successfully")
        @CsvSource({ "Ana", "Luis", "María" })
        void createUser_SavesSuccessfully(String name) {

            // GIVEN (arrange)
            when(repository.save(any(User.class)))
                    .thenAnswer(inv -> new User(1L, name));

            // WHEN (act)
            User result = service.create(name);

            // THEN (assert)
            ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
            verify(repository).save(captor.capture());

            assertAll(
                    () -> assertEquals(name, captor.getValue().getName()),
                    () -> assertNotNull(result.getId()),
                    () -> assertEquals(name, result.getName())
            );
        }
        @Test
        @Disabled("Disabled until validation is implemented")
        void createUser_BlankName_ThrowsException() {
            assertThrows(IllegalArgumentException.class, () -> service.create(" "));

            verify(repository, never()).save(any());

        }
    }

    @Nested
    @DisplayName("findById() method")
    class FindUserTests {

        @Test
        void findById_Existing_ReturnsUser() {
            when(repository.findById(1L))
                    .thenReturn(Optional.of(new User(1L, "Ana")));

            User result = service.findById(1L);

            assertAll(
                    () -> assertNotNull(result),
                    () -> assertEquals(1L, result.getId()),
                    () -> assertEquals("Ana", result.getName())
            );
        }

        @Test
        void findById_NotFound_ThrowsException() {
            when(repository.findById(99L)).thenReturn(Optional.empty());
            assertThrows(RuntimeException.class, () -> service.findById(99L));
        }

        @ParameterizedTest
        @CsvSource({ "testMAl1", "2TEesTMAL2" })
        void findByDni_InvalidFormat_throws(String dni) {
            assertThrows(IllegalArgumentException.class, () -> service.findByDni(dni));
            verify(repository, never()).findByDni(anyString());
        }


        @ParameterizedTest
        @CsvSource({ "1TESTbien" })
        void findByDni_Valid_OK(String dni) {
            User mocked = new User(1L, "Test", 30, "ES", dni.toUpperCase());
            when(repository.findByDni(dni.toUpperCase()))
                    .thenReturn(mocked);

            User result = service.findByDni(dni);

            assertNotNull(result);
            assertEquals(dni.toUpperCase(), result.getDni());
            verify(repository).findByDni(dni.toUpperCase());
        }
    }
}
