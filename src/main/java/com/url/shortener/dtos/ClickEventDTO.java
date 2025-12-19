package com.url.shortener.dtos;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

import lombok.Data;


@Data
public class ClickEventDTO {
	private LocalDate clickDate;
	private Long count;
}
