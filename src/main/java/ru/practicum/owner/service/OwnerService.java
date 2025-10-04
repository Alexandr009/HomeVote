package ru.practicum.owner.service;

import ru.practicum.owner.model.Owner;
import ru.practicum.owner.model.OwnerRequestDto;

public interface OwnerService {
    public Owner createOwner(OwnerRequestDto owner);
}
