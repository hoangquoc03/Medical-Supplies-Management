
package org.example.medicalsupplies.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "supplies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Supply {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;
    private String specification;
    private String provider;
    private String unit;
    private Integer quantity = 0;
    private Boolean isDeleted = false;
}

