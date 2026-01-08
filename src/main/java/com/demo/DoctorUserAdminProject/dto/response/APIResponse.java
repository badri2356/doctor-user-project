package com.demo.DoctorUserAdminProject.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class APIResponse {
    private Boolean isError;
    private Object data;
    private String message;
}
