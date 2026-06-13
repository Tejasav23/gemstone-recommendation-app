package com.hamarapandit.gemstone_app.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class HistoryResponse {

    private Long id;
    private String userName;
    private LocalDate birthDate;
    private String zodiacSign;
    private String gemstone;
}
