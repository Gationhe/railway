package com.gationhe.railway.internal.interfaces.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class CreateDepartmentRequest {

    /** 單位代號 */
    @NotBlank(message = "depNo 不能為空")
    @Size(max = 10, message = "depNo 長度不得超過 10")
    private String depNo;

    /** 單位名稱 */
    @NotBlank(message = "depName 不能為空")
    @Size(max = 50, message = "depName 長度不得超過 50")
    private String depName;

    /** 單位負責人員工代號 */
    @NotBlank(message = "depLeaderEmpId 不能為空")
    @Size(max = 10, message = "depLeaderEmpId 長度不得超過 10")
    private String depLeaderEmpId;

    /** 單位階層 */
    @NotBlank(message = "depLayer 不能為空")
    @Size(max = 10, message = "depLayer 長度不得超過 10")
    private String depLayer;

    /** 上層單位 */
    @Size(max = 10, message = "upperDep 長度不得超過 10")
    private String upperDep;

}
