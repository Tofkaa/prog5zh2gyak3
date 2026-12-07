package hu.mik.pte.prog5.turaklub.service;

import hu.mik.pte.prog5.turaklub.dto.HikerDTO;
import hu.mik.pte.prog5.turaklub.dto.SaveHikerDTO;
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
public class HikerServiceImpl implements HikerService {

    private final HikerRepository hikerRepository;
    private final TourRepository tourRepository;

    public HikerServiceImpl(HikerRepository hikerRepository, TourRepository tourRepository) {
        this.hikerRepository = hikerRepository;
        this.tourRepository = tourRepository;
    }


    public List<HikerDTO> listHikers() {
        return this.hikerRepository.findAll()
                .stream()
                .map(HikerDTO::from)
                .collect(Collectors.toList());
    }

    public HikerDTO loadHiker(Long id) {
        Hiker loadedHiker = this.getHikerOrThrow(id);
        return HikerDTO.from(loadedHiker);
    }

    @Transactional
    public HikerDTO createHiker(SaveHikerDTO dto) {
        Hiker hiker = new Hiker();
        hiker.setName(dto.getName());
        hiker.setEmail(dto.getEmail());
        Hiker savedHiker = this.hikerRepository.save(hiker);
        return HikerDTO.from(savedHiker);
    }

    @Transactional
    public HikerDTO updateHiker(Long id, SaveHikerDTO dto) {
        Hiker hiker =  this.getHikerOrThrow(id);
        hiker.setName(dto.getName());
        hiker.setEmail(dto.getEmail());
        Hiker savedHiker = this.hikerRepository.save(hiker);
        return HikerDTO.from(savedHiker);
    }

    @Transactional
    public void deleteHiker(Long id) {
        Hiker hiker = this.getHikerOrThrow(id);

        for (Tour tour : tourRepository.findDistinctByHikers_Id(id)) {
            tour.getHikers().remove(hiker);
        }

        tourRepository.flush();

        this.hikerRepository.delete(hiker);
    }

    private Hiker getHikerOrThrow(Long id) {
        return this.hikerRepository.findById(id).orElseThrow(
                () -> new NotFoundException("nem talalhato a megadott id-val: "+ id)
        );
    }
}
