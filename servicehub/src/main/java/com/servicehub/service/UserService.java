package com.servicehub.service;
import com.servicehub.exception.*; import com.servicehub.model.dto.request.*; import com.servicehub.model.dto.response.UserResponse; import com.servicehub.model.entity.UserEntity; import com.servicehub.repository.UserRepository; import org.springframework.stereotype.Service; import java.nio.charset.StandardCharsets; import java.security.MessageDigest; import java.security.NoSuchAlgorithmException; import java.util.List;
@Service public class UserService {
 private final UserRepository repository; public UserService(UserRepository repository){this.repository=repository;}
 public List<UserResponse> findAll(){return repository.findAll().stream().map(this::response).toList();}
 public UserResponse findById(Long id){return response(entity(id));}
 public UserResponse create(UserRequest r){ if(repository.existsByEmail(r.email())) throw new ConflictException("E-mail já cadastrado"); UserEntity e=new UserEntity(); apply(e,r); return response(repository.save(e)); }
 public UserResponse replace(Long id,UserRequest r){UserEntity e=entity(id); checkEmail(e,r.email()); apply(e,r); return response(repository.save(e));}
 public UserResponse patch(Long id,UserPatchRequest r){UserEntity e=entity(id); if(r.email()!=null){checkEmail(e,r.email());e.setEmail(r.email());} if(r.fullName()!=null)e.setFullName(r.fullName()); if(r.password()!=null)e.setPasswordHash(hash(r.password())); if(r.phone()!=null)e.setPhone(r.phone()); if(r.bio()!=null)e.setBio(r.bio()); if(r.avatarUrl()!=null)e.setAvatarUrl(r.avatarUrl()); if(r.active()!=null)e.setActive(r.active()); return response(repository.save(e));}
 public void delete(Long id){repository.delete(entity(id));}
 private UserEntity entity(Long id){return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Usuário não encontrado"));}
 private void checkEmail(UserEntity e,String email){if(!e.getEmail().equalsIgnoreCase(email)&&repository.existsByEmail(email))throw new ConflictException("E-mail já cadastrado");}
 private void apply(UserEntity e,UserRequest r){e.setFullName(r.fullName());e.setEmail(r.email());e.setPasswordHash(hash(r.password()));e.setPhone(r.phone());e.setBio(r.bio());e.setAvatarUrl(r.avatarUrl());e.setActive(r.active()==null||r.active());}
 private String hash(String v){try{return java.util.HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(v.getBytes(StandardCharsets.UTF_8)));}catch(NoSuchAlgorithmException e){throw new IllegalStateException(e);}}
 private UserResponse response(UserEntity e){return new UserResponse(e.getId(),e.getFullName(),e.getEmail(),e.getPhone(),e.getBio(),e.getAvatarUrl(),e.isActive(),e.getCreatedAt(),e.getUpdatedAt());}
}
