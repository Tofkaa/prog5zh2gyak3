package hu.mik.pte.prog5.turaklub.service;

import hu.mik.pte.prog5.turaklub.dto.HikerDTO;
import hu.mik.pte.prog5.turaklub.dto.SaveTourDTO;
import hu.mik.pte.prog5.turaklub.dto.TourDTO;
import hu.mik.pte.prog5.turaklub.entity.Hiker;
import hu.mik.pte.prog5.turaklub.entity.Tour;
import hu.mik.pte.prog5.turaklub.repository.HikerRepository;
import hu.mik.pte.prog5.turaklub.repository.TourRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class TourServiceImpl implements TourService {

    private final TourRepository tourRepository;
    private final HikerRepository hikerRepository;

    public TourServiceImpl(TourRepository tourRepository, HikerRepository hikerRepository) {
        this.tourRepository = tourRepository;
        this.hikerRepository = hikerRepository;
    }

    public List<TourDTO> listTours() {
        return this.tourRepository.findByArchivedFalse()
                .stream()
                .map(TourDTO::from)
                .collect(Collectors.toList());
    }

    public TourDTO loadTour(Long id) {
        Tour loadedTour = this.getTourOrThrow(id);
        return TourDTO.from(loadedTour);
    }

    @Transactional
    public TourDTO createTour(SaveTourDTO dto) {
        Tour tour = new Tour(false, dto.getDistanceKm(), dto.getName(), null);
        Tour savedTour = this.tourRepository.save(tour);
        return TourDTO.from(savedTour);
    }

    @Transactional
    public TourDTO updateTour(Long id, SaveTourDTO dto) {
        Tour tour = this.getTourOrThrow(id);
        tour.setName(dto.getName());
        tour.setDistanceKm(dto.getDistanceKm());

        Tour savedTour = this.tourRepository.save(tour);
        return TourDTO.from(savedTour);
    }

    @Transactional
    public void deleteTour(Long id) {
        Tour tour = this.getTourOrThrow(id);
        tour.setArchived(true);
    }

    public List<HikerDTO> listHikers(Long tourId) {
        Tour tour = this.getTourOrThrow(tourId);
        return tour.getHikers()
                .stream()
                .map(HikerDTO::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public void enrollHiker(Long tourId, Long hikerId) {
        Tour tour =  this.getTourOrThrow(tourId);
        Hiker hiker = this.getHikerOrThrow(hikerId);

        tour.getHikers().add(hiker);
    }

    @Transactional
    public void dropHiker(Long tourId, Long hikerId) {
        Tour tour =  this.getTourOrThrow(tourId);
        Hiker hiker = this.getHikerOrThrow(hikerId);

        tour.getHikers().remove(hiker);
    }

    private Tour getTourOrThrow(Long id) {
        return this.tourRepository.findById(id).orElseThrow(
                () -> new NotFoundException("nem talalhato a megadott id-val: "+ id)
        );
    }

    private Hiker getHikerOrThrow(Long id) {
        return this.hikerRepository.findById(id).orElseThrow(
                () -> new NotFoundException("nem talalhato a megadott id-val: "+ id)
        );
    }
}
