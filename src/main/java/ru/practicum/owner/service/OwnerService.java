package ru.practicum.owner.service;

import ru.practicum.owner.model.Owner;
import ru.practicum.owner.model.OwnerRequestDto;

import java.util.List;

public interface OwnerService {
    public Owner createOwner(OwnerRequestDto owner);
    public List<Owner> getAllOwner();
}
