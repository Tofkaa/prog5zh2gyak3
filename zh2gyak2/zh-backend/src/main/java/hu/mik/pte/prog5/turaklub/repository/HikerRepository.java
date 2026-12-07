package hu.mik.pte.prog5.turaklub.repository;

import hu.mik.pte.prog5.turaklub.entity.Hiker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HikerRepository extends JpaRepository<Hiker, Long> {
    // TODO: adattárolási műveletek.
}
