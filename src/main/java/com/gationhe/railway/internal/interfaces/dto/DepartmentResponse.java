package com.gationhe.railway.internal.interfaces.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentResponse {

    /** 單位代號 */
    private String depNo;

    /** 單位名稱 */
    private String depName;

    /** 單位負責人員工代號 */
    private String depLeaderEmpId;

    /** 單位階層 */
    private String depLayer;

    /** 上層單位 */
    private String upperDep;

}
