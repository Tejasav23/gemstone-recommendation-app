package com.hamarapandit.gemstone_app.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Gemstone {

    @Id
    @GeneratedValue
    private Long id;

    private String zodiacSign;
    private String name;
    private String color;
    private String planet;
    private String benefits;
}
