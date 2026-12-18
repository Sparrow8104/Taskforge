package com.anchal.taskforge.dtos.error;

import java.util.List;
import java.util.Map;

public record ErrorResponseDto(
        String message ,
        String status ,
        Map<String,String> errors

){}

