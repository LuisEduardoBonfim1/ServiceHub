package com.servicehub.service;
import com.servicehub.exception.*; import com.servicehub.model.dto.request.UserRequest; import com.servicehub.model.entity.UserEntity; import com.servicehub.repository.UserRepository; import org.junit.jupiter.api.*; import org.mockito.*; import java.util.*; import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
class UserServiceTest {
 @Mock UserRepository repository; @Mock org.springframework.security.crypto.password.PasswordEncoder passwordEncoder; @InjectMocks UserService service;
 @BeforeEach void setUp(){MockitoAnnotations.openMocks(this);}
 private UserRequest request(){return new UserRequest("Ana Souza","ana@email.com","senha123","11999999999",null,null,true);}
 @Test void createsUser(){when(repository.existsByEmail("ana@email.com")).thenReturn(false); when(passwordEncoder.encode("senha123")).thenReturn("bcrypt-hash"); when(repository.save(any())).thenAnswer(i->{UserEntity e=i.getArgument(0);e.setId(1L);return e;}); assertEquals(1L,service.create(request()).id()); verify(repository).save(argThat(e->"bcrypt-hash".equals(e.getPasswordHash())));}
 @Test void rejectsDuplicateEmail(){when(repository.existsByEmail("ana@email.com")).thenReturn(true); assertThrows(ConflictException.class,()->service.create(request()));}
 @Test void findsAndDeletesExistingUser(){UserEntity entity=new UserEntity();entity.setId(1L);entity.setFullName("Ana");entity.setEmail("ana@email.com");entity.setPasswordHash("hash"); when(repository.findById(1L)).thenReturn(Optional.of(entity)); assertEquals("Ana",service.findById(1L).fullName()); service.delete(1L); verify(repository).delete(entity);}
 @Test void returnsNotFoundForMissingUser(){when(repository.findById(99L)).thenReturn(Optional.empty()); assertThrows(ResourceNotFoundException.class,()->service.findById(99L));}
}
