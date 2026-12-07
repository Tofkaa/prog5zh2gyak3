package hu.mik.pte.prog5.turaklub.service;

import hu.mik.pte.prog5.turaklub.dto.HikerDTO;
import hu.mik.pte.prog5.turaklub.dto.SaveHikerDTO;

import java.util.List;

public interface HikerService {
    public List<HikerDTO> listHikers();

    public HikerDTO loadHiker(Long id);

    public HikerDTO createHiker(SaveHikerDTO dto);

    public HikerDTO updateHiker(Long id, SaveHikerDTO dto);

    public void deleteHiker(Long id);
}
