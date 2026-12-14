package com.gationhe.railway.internal.domain.vo;

import java.util.List;

public record DepartmentSearchCriteria(
        String depNo,
        String depName,
        String depLeaderEmpId,
        List<String> depLayerList) {

    public DepartmentSearchCriteria {
        depLayerList = depLayerList == null ? List.of() : List.copyOf(depLayerList);
    }

    public static DepartmentSearchCriteria empty() {
        return new DepartmentSearchCriteria(null, null, null, List.of());
    }
}
