package com.gationhe.railway.internal.application.command;

import java.util.List;

public record SearchDepartmentCommand(
        String depNo,
        String depName,
        String depLeaderEmpId,
        List<String> depLayerList) {

    public SearchDepartmentCommand {
        depLayerList = depLayerList == null ? List.of() : List.copyOf(depLayerList);
    }

    public static SearchDepartmentCommand empty() {
        return new SearchDepartmentCommand(null, null, null, List.of());
    }
}
