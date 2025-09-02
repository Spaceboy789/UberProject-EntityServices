package com.example.UberProject_EntityService.models;

import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExactLocation extends BaseModel{
    private Double latitude;
    private Double longitude;
}
