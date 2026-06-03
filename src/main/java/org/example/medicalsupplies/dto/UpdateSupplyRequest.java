package org.example.medicalsupplies.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateSupplyRequest {
    @NotBlank(message = "Tên vật tư không được để trống")
    private String name;

    private String specification;
    private String provider;
}
