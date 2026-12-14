package com.gationhe.railway.internal.application.result;

import com.gationhe.railway.internal.domain.aggregate.DepartmentAggregate;

public record DepartmentResult(
        String depNo,
        String depName,
        String depLeaderEmpId,
        String depLayer,
        String upperDep) {

    public static DepartmentResult from(DepartmentAggregate department) {
        if (department == null) {
            return null;
        }
        return new DepartmentResult(
                department.getDepNo(),
                department.getDepName(),
                department.getDepLeaderEmpId(),
                department.getDepLayer(),
                department.getUpperDep());
    }
}
