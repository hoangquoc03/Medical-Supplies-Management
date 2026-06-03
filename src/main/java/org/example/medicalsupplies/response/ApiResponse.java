package org.example.medicalsupplies.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse<T> {

    private int status;

    private String message;

    private T data;

    private LocalDateTime timestamp;
}