package org.restuarant.restuarant.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestuarantDTO {
    private int id;
    private String restuarantName;
    private String ownerName;
    private String email;
    private String phoneNumber;
}
