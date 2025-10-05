package ru.practicum.owner.controller;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.practicum.owner.model.Owner;
import ru.practicum.owner.model.OwnerRequestDto;
import ru.practicum.owner.service.OwnerService;

import java.util.List;

@RestController
@RequestMapping(path = "/owners")
@Slf4j
public class OwnerController {
    @Autowired
    private final OwnerService ownerService;

    public OwnerController(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    @GetMapping
    public List<Owner> getOwners() {
        List<Owner> listOwner = ownerService.getAllOwner();
        return listOwner;
    }

//    @GetMapping
//    public Owner getOwnerById(int id) {
//        return null;
//    }

    @PostMapping
    public Owner addOwner(@RequestBody OwnerRequestDto owner) {
        Owner newOwner = ownerService.createOwner(owner);
        log.info("New owner: " + newOwner);
        return newOwner;
    }

}
