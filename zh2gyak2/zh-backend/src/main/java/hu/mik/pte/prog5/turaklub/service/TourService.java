package hu.mik.pte.prog5.turaklub.service;

import hu.mik.pte.prog5.turaklub.dto.HikerDTO;
import hu.mik.pte.prog5.turaklub.dto.SaveTourDTO;
import hu.mik.pte.prog5.turaklub.dto.TourDTO;

import java.util.List;

public interface TourService {
    public List<TourDTO> listTours() ;
    public TourDTO loadTour(Long id) ;
    public TourDTO createTour(SaveTourDTO dto) ;

    public TourDTO updateTour(Long id, SaveTourDTO dto) ;

    public void deleteTour(Long id) ;

    public List<HikerDTO> listHikers(Long tourId) ;

    public void enrollHiker(Long tourId, Long hikerId);

    public void dropHiker(Long tourId, Long hikerId) ;

}
