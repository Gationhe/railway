package com.gationhe.railway.internal.application.command;

public record CreateDepartmentCommand(
        String depNo,
        String depName,
        String depLeaderEmpId,
        String depLayer,
        String upperDep) {
}
