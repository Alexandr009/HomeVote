package ru.practicum.owner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.practicum.owner.model.Owner;

public interface OwnerRepository extends JpaRepository<Owner, Integer> {
}
