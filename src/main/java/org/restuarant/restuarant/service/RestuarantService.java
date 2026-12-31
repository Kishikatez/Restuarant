package org.restuarant.restuarant.service;


import lombok.extern.slf4j.Slf4j;
import org.restuarant.restuarant.Exception.ResourceNotFoundException;
import org.restuarant.restuarant.dto.RestuarantDTO;
import org.restuarant.restuarant.dto.RestuarantNameNumber;
import org.restuarant.restuarant.entity.Restuarant;
import org.restuarant.restuarant.repository.RestuarantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class RestuarantService {
    @Autowired
    RestuarantRepository restuarantRepository;


    public List<Restuarant> getRestuarant() {
        return restuarantRepository.findAll();
    }

    public void setRestuarant(Restuarant restuarant) {
        log.info("The restarant saved successful");
        restuarantRepository.save(restuarant);

    }

    public void setAllRestuarant(List<Restuarant> restuarantList) {
        log.trace("The Restuarantlist is saved ");
        restuarantRepository.saveAll(restuarantList);
    }

    public Restuarant getRestuarantById(int id) {
        return restuarantRepository.findById(id).orElse(new Restuarant());
    }


    public Restuarant updateRestuarant(Restuarant restuarant) {
        return restuarantRepository.save(restuarant);
    }


    public void deleteResturarant(int id) {
        log.warn("Deletes by id ");
        restuarantRepository.deleteById(id);

    }

    public Restuarant deleteReturnRestuarant(int id) {
        Restuarant delted = restuarantRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Restuarant not found with id :"+id));
        restuarantRepository.delete(delted);
        log.info("Deleted the whole entity");
        return delted;
    }
//    @ExceptionHandler(ResourceNotFoundException.class)
//    public ResponseEntity<String> handleNotFound(ResourceNotFoundException ex) {
//        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
//    }

    // dtos--------------------------------------

    // Save using DTO
    public RestuarantDTO createRestuarant(RestuarantDTO dto) {
        // 1. Convert DTO -> Entity
        Restuarant entity = mapToEntity(dto);

        // 2. Save Entity to MySQL
        Restuarant savedEntity = restuarantRepository.save(entity);
        // 3. Convert saved Entity -> DTO and return
        return mapToDTO(savedEntity);
    }

    // Get all as DTOs
    public List<RestuarantDTO> getAllRestuarants() {
        return restuarantRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // Helper: DTO -> Entity
    private Restuarant mapToEntity(RestuarantDTO dto) {
        Restuarant restuarant = new Restuarant();
        restuarant.setRestuarantName(dto.getRestuarantName());
        restuarant.setOwnerName(dto.getOwnerName());
        restuarant.setEmail(dto.getEmail());
        restuarant.setPhoneNumber(dto.getPhoneNumber());
        return restuarant;
    }

    // Helper: Entity -> DTO
    private RestuarantDTO mapToDTO(Restuarant entity) {
        return new RestuarantDTO(
                entity.getId(),
                entity.getRestuarantName(),
                entity.getOwnerName(),
                entity.getEmail(),
                entity.getPhoneNumber()
        );
    }
//-------------these are my dto
    public String addRestuarantDTO(RestuarantDTO restuarantDTO) {
//        Restuarant tempRestuarant = mapToEntity2(restuarantDTO);
//        restuarantRepository.save(tempRestuarant);
        restuarantRepository.save(mapToEntity(restuarantDTO));
        return "Saved successful";
    }

    private Restuarant mapToEntity2(RestuarantDTO restuarantDTO) {
        Restuarant restuarant = new Restuarant();
        restuarant.setId(restuarantDTO.getId());
        restuarant.setRestuarantName(restuarantDTO.getRestuarantName());
        restuarant.setOwnerName(restuarantDTO.getOwnerName());
        restuarant.setEmail(restuarantDTO.getEmail());
        restuarant.setPhoneNumber(restuarantDTO.getPhoneNumber());
       return restuarant;
    }

    public List<RestuarantDTO> getRestuarantDTO() {
        List<Restuarant> restuarantList =restuarantRepository.findAll();
        List<RestuarantDTO> restuarantDTOList = new ArrayList<>();
                for(Restuarant restuarant:restuarantList){
                    restuarantDTOList.add(mapTODTO2(restuarant));
                }
                return restuarantDTOList;
    }

    private RestuarantDTO mapTODTO2(Restuarant restuarant) {
        RestuarantDTO restuarant1= new RestuarantDTO();
        restuarant1.setId(restuarant.getId());
        restuarant1.setRestuarantName(restuarant.getRestuarantName());
        restuarant1.setOwnerName(restuarant.getOwnerName());
        restuarant1.setEmail(restuarant.getEmail());
        restuarant1.setPhoneNumber(restuarant.getPhoneNumber());
        return restuarant1;
    }

    public List<RestuarantNameNumber> getRestuarantNameNumber() {
       return restuarantRepository.findAll()
               .stream()
               .map(this::maptoDTO3)
               .toList();
    }

    private RestuarantNameNumber maptoDTO3(Restuarant restuarant) {
        return new RestuarantNameNumber(
                restuarant.getId(),
                restuarant.getRestuarantName(),
                restuarant.getPhoneNumber()
        );
    }

    public List<Restuarant> getResturantByOpen(Boolean isOpen) {
        log.info("Fetching restaurants with isOpen={}", isOpen);
         List<Restuarant> restuarants= restuarantRepository.findByIsOpen(isOpen);
        log.debug("Found {} restaurants", restuarants.size());
        return restuarants;
    }

    public void deleteAllRestuarant() {
        restuarantRepository.deleteAll();

    }

    public List<Restuarant> getRestuarantByIsOpenAndRating(Boolean isOpen, double rating) {
        return restuarantRepository.findByIsOpenAndRating(isOpen,rating);
    }
}
