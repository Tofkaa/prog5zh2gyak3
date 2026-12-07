package hu.mik.pte.prog5.turaklub.controller;

import hu.mik.pte.prog5.turaklub.dto.HikerDTO;
import hu.mik.pte.prog5.turaklub.dto.SaveTourDTO;
import hu.mik.pte.prog5.turaklub.dto.TourDTO;
import hu.mik.pte.prog5.turaklub.service.TourService;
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
@RequestMapping("/api/tours")
@Tag(name="Tours", description = "Tours, and hikers registered to tours")
public class TourController {

    private final TourService tourService;
    public TourController(TourService tourService) {
        this.tourService = tourService;
    }

    @GetMapping
    @Operation(operationId = "getTours", summary = "lists all tours")
    public List<TourDTO> getTours() {
        return this.tourService.listTours();
    }

    @GetMapping("/{id}")
    @Operation(operationId = "getTour", summary = "gets a tour by id")
    public TourDTO getTour(@Parameter(description = "id of the tour")@PathVariable Long id) {
        return this.tourService.loadTour(id);
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(operationId = "createTour", summary = "creates a tour")
    public ResponseEntity<TourDTO> createTour(@Valid @RequestBody SaveTourDTO tourDTO) {
        TourDTO tour = this.tourService.createTour(tourDTO);
        URI location = URI.create("/api/tours/" + tour.getId());
        return ResponseEntity.created(location).body(tour);
    }

    @PutMapping(value = "/{id}", produces =  MediaType.APPLICATION_JSON_VALUE)
    @Operation(operationId = "updateTour", summary = "updates a tour based on id")
    public TourDTO updateTour(@Parameter(description = "id of the tour")@PathVariable Long id, @Valid @RequestBody SaveTourDTO tourDTO) {
        return this.tourService.updateTour(id, tourDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(operationId = "deleteTour", summary = "deletes a tour based on id")
    public void deleteTour(@Parameter(description = "id of the tour")@PathVariable Long id) {
        this.tourService.deleteTour(id);
    }

    @GetMapping("/{tourId}/hikers")
    @Operation(operationId = "getHikers", summary = "gets hikers registered to the tour by tourid")
    public List<HikerDTO> getHikers(@Parameter(description = "id of tour")@PathVariable Long tourId) {
        return this.tourService.listHikers(tourId);
    }

    @PutMapping(value = "/{tourId}/hikers/{hikerId}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(operationId = "enrollHiker", summary = "enrolls a hiker to a tour")
    public void enrollHiker(@Parameter(description = "id of tour")@PathVariable Long tourId, @Parameter(description = "id of hiker")@PathVariable Long hikerId) {
         this.tourService.enrollHiker(tourId,hikerId);
    }

    @DeleteMapping("/{tourId}/hikers/{hikerId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(operationId = "dropHiker", summary = "drops a hiker from a tour")
    public void dropHiker(@Parameter(description = "id of tour")@PathVariable Long tourId, @Parameter(description = "id of hiker")@PathVariable Long hikerId) {
        this.tourService.dropHiker(tourId,hikerId);
    }
}
