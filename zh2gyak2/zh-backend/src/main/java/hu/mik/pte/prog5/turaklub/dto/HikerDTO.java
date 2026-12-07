package hu.mik.pte.prog5.turaklub.dto;

import hu.mik.pte.prog5.turaklub.entity.Hiker;

public class HikerDTO {

    private Long id;
    private String name;
    private String email;

    public static HikerDTO from(Hiker hiker) {
        HikerDTO dto = new HikerDTO();
        dto.id = hiker.getId();
        dto.name = hiker.getName();
        dto.email = hiker.getEmail();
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
