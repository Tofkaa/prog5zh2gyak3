package hu.mik.pte.prog5.turaklub.controller;

import hu.mik.pte.prog5.turaklub.dto.HikerDTO;
import hu.mik.pte.prog5.turaklub.dto.SaveHikerDTO;
import hu.mik.pte.prog5.turaklub.service.HikerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/hikers")
@Tag(name="Hikers", description = "Hikers crud")
public class HikerController {

    private final HikerService hikerService;


    public HikerController(HikerService hikerService) {
        this.hikerService = hikerService;
    }

    @GetMapping
    @Operation(operationId = "getHikers", summary = "lists all hikers")
    public List<HikerDTO> getHikers() {
        return this.hikerService.listHikers();
    }

    @GetMapping("/{id}")
    @Operation(operationId = "getHiker", summary="lists a specific hiker")
    public HikerDTO getHiker(@PathVariable @Parameter(description = "id of the hiker")Long id) {
        return this.hikerService.loadHiker(id);
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(operationId = "createHiker", summary = "creates a new hiker")
    public ResponseEntity<HikerDTO> createHiker(@RequestBody @Valid SaveHikerDTO dto) {
        HikerDTO hikerDTO = this.hikerService.createHiker(dto);
        URI location = URI.create("/api/hikers/" + hikerDTO.getId());
        return ResponseEntity.created(location).body(hikerDTO);
    }

    @PutMapping(value = "/{id}", produces =  MediaType.APPLICATION_JSON_VALUE)
    @Operation(operationId = "updateHiker", summary = "updates a specific hiker")
    public HikerDTO updateHiker(@RequestBody @Valid SaveHikerDTO dto, @Parameter(description = "id of the hiker")@PathVariable Long id) {
        return this.hikerService.updateHiker(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(operationId = "deleteHiker", summary = "deletes a hiker by id")
    public void deleteHiker(@Parameter(description = "id of the hiker")@PathVariable Long id) {
        this.hikerService.deleteHiker(id);
    }

}
