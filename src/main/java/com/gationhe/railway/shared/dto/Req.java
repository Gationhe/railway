package com.gationhe.railway.shared.dto;

import java.io.Serializable;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Req<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    @Valid
    private T tranrq;

}
