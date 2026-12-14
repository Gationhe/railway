package com.gationhe.railway.internal.interfaces.dto;

import java.util.List;

import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class SearchDepartmentRequest {

    /** 單位代號 */
    @Size(max = 10, message = "depNo 長度不得超過 10")
    private String depNo;

    /** 單位名稱 */
    @Size(max = 50, message = "depName 長度不得超過 50")
    private String depName;

    /** 單位負責人員工代號 */
    @Size(max = 10, message = "depLeaderEmpId 長度不得超過 10")
    private String depLeaderEmpId;

    /** 單位階層清單 */
    private List<@Size(max = 10, message = "depLayer 長度不得超過 10") String> depLayerList;

}
