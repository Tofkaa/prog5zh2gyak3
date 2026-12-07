package hu.mik.pte.prog5.turaklub.dto;

import hu.mik.pte.prog5.turaklub.entity.Tour;

public class TourDTO {

    private Long id;
    private String name;
    private Integer distanceKm;

    public static TourDTO from(Tour tour) {
        TourDTO dto = new TourDTO();
        dto.id = tour.getId();
        dto.name = tour.getName();
        dto.distanceKm = tour.getDistanceKm();
        return dto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(Integer distanceKm) {
        this.distanceKm = distanceKm;
    }
}
