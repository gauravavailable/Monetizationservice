package org.jsp.monetizationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class AppresponseDTO {

    private String statusCode;
    private String statusMessage;
    private String errorMessage;
    private Object data;
}
