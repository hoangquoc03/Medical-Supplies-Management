package org.example.medicalsupplies.entity;

import jakarta.persistence.*;

import lombok.*;
import org.example.medicalsupplies.enums.TransactionType;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "supply_id")
    private Supply supply;

    private Integer amount;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private LocalDateTime transactionTime;
}