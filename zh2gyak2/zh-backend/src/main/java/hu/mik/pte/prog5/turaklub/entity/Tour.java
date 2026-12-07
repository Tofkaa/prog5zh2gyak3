package hu.mik.pte.prog5.turaklub.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Tour {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 255, nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer distanceKm;

    @Column(nullable = false)
    private Boolean archived = false;

    @ManyToMany
    @JoinTable(name = "tour_hiker",
    joinColumns = @JoinColumn(name = "tour_id"),
    inverseJoinColumns = @JoinColumn(name="hiker_id"))
    private Set<Hiker> hikers = new HashSet<Hiker>();

    public Set<Hiker> getHikers() {
        return hikers;
    }

    public void setHikers(Set<Hiker> hikers) {
        this.hikers = hikers;
    }

    protected Tour() {}

    public Tour(Boolean archived, Integer distanceKm, String name, Long id) {
        this.archived = archived;
        this.distanceKm = distanceKm;
        this.name = name;
        this.id = id;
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

    public Boolean getArchived() {
        return archived;
    }

    public void setArchived(Boolean archived) {
        this.archived = archived;
    }
}
