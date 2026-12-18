package com.anchal.taskforge.dtos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class JobRequestDto {

    @NotBlank(message = "Type is required")
    @NotNull(message = "Type can not be null")
    private String type;

    @NotBlank(message = "Payload is required")
    @NotNull(message = "Payload can not be null")
    private String payload;
}
