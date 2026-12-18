package com.anchal.taskforge.dtos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class JobRequestDto {

    @NotBlank(message = "Type is required and must not be null")
    @Size(max = 100, message = "Type can not exceed 100 characters")
    private String type;

    @NotBlank(message = "Payload is required and must not be null")
    private String payload;
}
