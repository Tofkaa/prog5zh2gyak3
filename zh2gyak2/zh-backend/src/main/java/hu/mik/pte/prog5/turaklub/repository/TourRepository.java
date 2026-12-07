package hu.mik.pte.prog5.turaklub.repository;

import hu.mik.pte.prog5.turaklub.entity.Tour;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TourRepository extends JpaRepository<Tour, Long> {

    List<Tour>findByArchivedFalse();

    List<Tour> findDistinctByHikers_Id(Long id);
}
