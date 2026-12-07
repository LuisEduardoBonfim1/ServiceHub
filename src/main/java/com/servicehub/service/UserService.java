package com.servicehub.service;

import com.servicehub.exception.*;
import com.servicehub.model.dto.request.*;
import com.servicehub.model.dto.response.UserResponse;
import com.servicehub.model.entity.UserEntity;
import com.servicehub.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service public class UserService {
 private final UserRepository repository; private final PasswordEncoder passwordEncoder;
 public UserService(UserRepository repository, PasswordEncoder passwordEncoder){this.repository=repository;this.passwordEncoder=passwordEncoder;}
 public List<UserResponse> findAll(){return repository.findAll().stream().map(this::response).toList();}
 public UserResponse findById(Long id){return response(entity(id));}
 public UserResponse findByIdForOwner(Long id, Long callerId){return response(owner(id, callerId));}
 public UserResponse create(UserRequest r){ String email=email(r.email()); if(repository.existsByEmail(email)) throw new ConflictException("E-mail já cadastrado"); UserEntity e=new UserEntity(); apply(e,r); return response(repository.save(e)); }
 public UserResponse register(RegisterRequest r){ String email=email(r.email()); if(repository.existsByEmail(email)) throw new ConflictException("E-mail já cadastrado"); if(r.role()==com.servicehub.model.entity.Role.ADMIN) throw new AccessDeniedException("Cadastro de administrador não permitido"); UserEntity e=new UserEntity(); e.setFullName(r.fullName().trim());e.setEmail(email);e.setPasswordHash(passwordEncoder.encode(r.password()));e.setRole(r.role());e.setActive(true);return response(repository.save(e)); }
 public UserResponse replace(Long id,UserRequest r){UserEntity e=entity(id); checkEmail(e,r.email()); apply(e,r); return response(repository.save(e));}
 public UserResponse replaceForOwner(Long id,UserRequest r,Long callerId){UserEntity e=owner(id,callerId);checkEmail(e,r.email());apply(e,r);return response(repository.save(e));}
 public UserResponse patch(Long id,UserPatchRequest r){UserEntity e=entity(id); patch(e,r);return response(repository.save(e));}
 public UserResponse patchForOwner(Long id,UserPatchRequest r,Long callerId){UserEntity e=owner(id,callerId);patch(e,r);return response(repository.save(e));}
 public void delete(Long id){repository.delete(entity(id));}
 public void deleteForOwner(Long id,Long callerId){repository.delete(owner(id,callerId));}
 private void patch(UserEntity e,UserPatchRequest r){if(r.email()!=null){checkEmail(e,r.email());e.setEmail(email(r.email()));} if(r.fullName()!=null)e.setFullName(r.fullName().trim()); if(r.password()!=null)e.setPasswordHash(passwordEncoder.encode(r.password())); if(r.phone()!=null)e.setPhone(r.phone().trim()); if(r.bio()!=null)e.setBio(r.bio().trim()); if(r.avatarUrl()!=null)e.setAvatarUrl(r.avatarUrl().trim()); if(r.active()!=null)e.setActive(r.active());}
 private UserEntity entity(Long id){return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Usuário não encontrado"));}
 private UserEntity owner(Long id,Long callerId){UserEntity e=entity(id);if(!e.getId().equals(callerId))throw new AccessDeniedException("Acesso negado");return e;}
 private void checkEmail(UserEntity e,String email){if(!e.getEmail().equalsIgnoreCase(email(email))&&repository.existsByEmail(email(email)))throw new ConflictException("E-mail já cadastrado");}
 private void apply(UserEntity e,UserRequest r){e.setFullName(r.fullName().trim());e.setEmail(email(r.email()));e.setPasswordHash(passwordEncoder.encode(r.password()));e.setPhone(blankToNull(r.phone()));e.setBio(blankToNull(r.bio()));e.setAvatarUrl(blankToNull(r.avatarUrl()));e.setActive(r.active()==null||r.active());}
 private String email(String value){return value.trim().toLowerCase();} private String blankToNull(String value){return value==null||value.isBlank()?null:value.trim();}
 private UserResponse response(UserEntity e){return new UserResponse(e.getId(),e.getFullName(),e.getEmail(),e.getPhone(),e.getBio(),e.getAvatarUrl(),e.isActive(),e.getRole(),e.getCreatedAt(),e.getUpdatedAt());}
}
