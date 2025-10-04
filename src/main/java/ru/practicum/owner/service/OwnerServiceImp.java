package ru.practicum.owner.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.practicum.owner.model.Owner;
import ru.practicum.owner.model.OwnerRequestDto;
import ru.practicum.owner.repository.OwnerRepository;

@Service
public class OwnerServiceImp implements OwnerService {

    private final OwnerRepository ownerRepository;

    public OwnerServiceImp(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    @Override
    public Owner createOwner(OwnerRequestDto owner) {
        Owner newOwner = new Owner();
        newOwner.setName(owner.getName());
        newOwner.setShare(owner.getShare());
        newOwner.setPremisesNumber(owner.getPremisesNumber());
        ownerRepository.save(newOwner);
        return newOwner;
    }
}
