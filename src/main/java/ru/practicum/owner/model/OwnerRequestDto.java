package ru.practicum.owner.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class OwnerRequestDto {
    String name;
    String premisesNumber;
    Integer share;
}
