package org.restuarant.restuarant.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Restuarant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String restuarantName;
    private String ownerName;
    private String email;
    private String phoneNumber;
    private String address;
    private String cusineType;
    private Boolean isOpen;
    private double rating;

//    static void main() {
//        email.indexOf()
//    }

}
