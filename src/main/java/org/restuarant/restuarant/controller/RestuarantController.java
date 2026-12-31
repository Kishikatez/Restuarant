package org.restuarant.restuarant.controller;

import org.restuarant.restuarant.dto.RestuarantDTO;
import org.restuarant.restuarant.dto.RestuarantNameNumber;
import org.restuarant.restuarant.entity.Restuarant;
import org.restuarant.restuarant.service.RestuarantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RestuarantController {

    @Autowired
    RestuarantService restuarantService;



    @GetMapping("/restuarant")
    public List<Restuarant> getRestuarant(){
        return restuarantService.getRestuarant();
    }

    @PostMapping("/restuarant")
    public String setRestuarant(@RequestBody Restuarant restuarant){
        restuarantService.setRestuarant(restuarant);
        return "Created successfully";
    }

    @PostMapping("/restuarant/addall")
    public String setAllRestuarant(@RequestBody List<Restuarant> restuarantList){
        restuarantService.setAllRestuarant(restuarantList);
        return "The bulk resturants created";
    }

    @GetMapping("/restuarant/{id}")
    public Restuarant getRestuarantById(@PathVariable("id") int id){
        return restuarantService.getRestuarantById(id);
    }

    @PutMapping("/restuarant")
    public Restuarant updateRestuarant(@RequestBody  Restuarant restuarant){
        return restuarantService.updateRestuarant(restuarant);
    }

    @DeleteMapping("/restuarant/{id}")
    public String deleteResturarant(@PathVariable("id") int id){
        restuarantService.deleteResturarant(id);
        return "THe entity deleted successfully";
    }

    @DeleteMapping("/restuarant/return/{id}")
    public ResponseEntity<Restuarant> deleteReturnRestuarant(@PathVariable("id") int id){
        Restuarant deleted = restuarantService.deleteReturnRestuarant(id);
        return new ResponseEntity<>(deleted,HttpStatus.OK);
    }

    @DeleteMapping("/restuarant/deleteall")
    public String deleteAllRestuarant(){
        restuarantService.deleteAllRestuarant();
        return "All Entities Successfully Deleted";
    }


    //------------ DTOS
    @PostMapping("/restuarant/dto")
    public ResponseEntity<RestuarantDTO> addRestuarant(@RequestBody RestuarantDTO dto) {
        RestuarantDTO saved = restuarantService.createRestuarant(dto);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/restuarant/dto")
    public ResponseEntity<List<RestuarantDTO>> getAll() {
        return ResponseEntity.ok(restuarantService.getAllRestuarants());
    }

    //---------- Normal dto without entitiy

    @PostMapping("/restuarant/dto/n")
    public String addRestuarantDTO(@RequestBody RestuarantDTO restuarantDTO){
        return restuarantService.addRestuarantDTO(restuarantDTO);
    }

    @GetMapping("/restuarant/dto/n")
    public List<RestuarantDTO> getRestuarantDTO(){
        return restuarantService.getRestuarantDTO();
    }
//---------dto for a restuarant name and number
    @GetMapping("/restuarant/details")
    public List<RestuarantNameNumber> getRestuarantNameNumber(){
        return restuarantService.getRestuarantNameNumber();
    }

    @GetMapping("/restuarant/getting/{open}")
    public List<Restuarant> getRestuarantByOpen(@PathVariable("open") Boolean open){
        return restuarantService.getResturantByOpen(open);
    }

    @PostMapping("/restuarant/filter")
    public List<Restuarant> getRestuarantByIsOpenAndRating(@Param("isOpen") Boolean isOpen,@Param("rating") double rating){
        return restuarantService.getRestuarantByIsOpenAndRating(isOpen,rating);
    }




}
