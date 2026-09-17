package com.servicehub.service;
import com.servicehub.exception.ResourceNotFoundException; import com.servicehub.model.dto.request.*; import com.servicehub.model.dto.response.ServiceResponse; import com.servicehub.model.entity.*; import com.servicehub.repository.*; import org.springframework.stereotype.Service; import java.util.List;
@Service public class ServiceService {
 private final ServiceRepository repository; private final UserRepository users; public ServiceService(ServiceRepository repository,UserRepository users){this.repository=repository;this.users=users;}
 public List<ServiceResponse> findAll(){return repository.findAll().stream().map(this::response).toList();} public ServiceResponse findById(Long id){return response(entity(id));}
 public ServiceResponse create(com.servicehub.model.dto.request.ServiceRequest r){ServiceEntity e=new ServiceEntity();apply(e,r);return response(repository.save(e));}
 public ServiceResponse replace(Long id,com.servicehub.model.dto.request.ServiceRequest r){ServiceEntity e=entity(id);apply(e,r);return response(repository.save(e));}
 public ServiceResponse patch(Long id,ServicePatchRequest r){ServiceEntity e=entity(id);if(r.title()!=null)e.setTitle(r.title());if(r.description()!=null)e.setDescription(r.description());if(r.price()!=null)e.setPrice(r.price());if(r.category()!=null)e.setCategory(r.category());if(r.providerId()!=null)e.setProvider(provider(r.providerId()));if(r.active()!=null)e.setActive(r.active());return response(repository.save(e));}
 public void delete(Long id){repository.delete(entity(id));}
 private ServiceEntity entity(Long id){return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Serviço não encontrado"));} private UserEntity provider(Long id){return users.findById(id).orElseThrow(()->new ResourceNotFoundException("Prestador não encontrado"));}
 private void apply(ServiceEntity e,com.servicehub.model.dto.request.ServiceRequest r){e.setTitle(r.title());e.setDescription(r.description());e.setPrice(r.price());e.setCategory(r.category());e.setProvider(provider(r.providerId()));e.setActive(r.active()==null||r.active());}
 private ServiceResponse response(ServiceEntity e){return new ServiceResponse(e.getId(),e.getTitle(),e.getDescription(),e.getPrice(),e.getCategory(),e.getProvider().getId(),e.isActive(),e.getCreatedAt());}
}
