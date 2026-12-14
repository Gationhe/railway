package com.gationhe.railway.internal.domain.aggregate;

import lombok.Getter;

@Getter
public class DepartmentAggregate {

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

    private DepartmentAggregate(
            String depNo,
            String depName,
            String depLeaderEmpId,
            String depLayer,
            String upperDep) {
        this.depNo = depNo;
        this.depName = depName;
        this.depLeaderEmpId = depLeaderEmpId;
        this.depLayer = depLayer;
        this.upperDep = upperDep;
    }

    public static DepartmentAggregate create(
            String depNo,
            String depName,
            String depLeaderEmpId,
            String depLayer,
            String upperDep) {
        return new DepartmentAggregate(
                depNo,
                depName,
                depLeaderEmpId,
                depLayer,
                upperDep);
    }

    public void update(
            String depName,
            String depLeaderEmpId,
            String depLayer,
            String upperDep) {
        this.depName = depName;
        this.depLeaderEmpId = depLeaderEmpId;
        this.depLayer = depLayer;
        this.upperDep = upperDep;
    }

    public static DepartmentAggregate restore(
            String depNo,
            String depName,
            String depLeaderEmpId,
            String depLayer,
            String upperDep) {
        return new DepartmentAggregate(
                depNo,
                depName,
                depLeaderEmpId,
                depLayer,
                upperDep);
    }
}
