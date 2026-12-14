package com.gationhe.railway.internal.interfaces.assembler;

import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.gationhe.railway.internal.application.command.CreateDepartmentCommand;
import com.gationhe.railway.internal.application.command.SearchDepartmentCommand;
import com.gationhe.railway.internal.application.command.UpdateDepartmentCommand;
import com.gationhe.railway.internal.application.result.DepartmentResult;
import com.gationhe.railway.internal.interfaces.dto.CreateDepartmentRequest;
import com.gationhe.railway.internal.interfaces.dto.DepartmentResponse;
import com.gationhe.railway.internal.interfaces.dto.SearchDepartmentRequest;
import com.gationhe.railway.internal.interfaces.dto.UpdateDepartmentRequest;

public class DepartmentAssembler {

    public static CreateDepartmentCommand toCreateDepartmentCommand(CreateDepartmentRequest request) {
        if (request == null) {
            return null;
        }
        return new CreateDepartmentCommand(
                request.getDepNo(),
                request.getDepName(),
                request.getDepLeaderEmpId(),
                request.getDepLayer(),
                request.getUpperDep());
    }

    public static UpdateDepartmentCommand toUpdateDepartmentCommand(UpdateDepartmentRequest request) {
        if (request == null) {
            return null;
        }
        return new UpdateDepartmentCommand(
                request.getDepNo(),
                request.getDepName(),
                request.getDepLeaderEmpId(),
                request.getDepLayer(),
                request.getUpperDep());
    }

    public static DepartmentResponse toDepartmentResponse(DepartmentResult department) {
        if (department == null) {
            return null;
        }
        return new DepartmentResponse(
                department.depNo(),
                department.depName(),
                department.depLeaderEmpId(),
                department.depLayer(),
                department.upperDep());
    }

    public static List<DepartmentResponse> toDepartmentResponseList(List<DepartmentResult> departments) {
        if (departments == null) {
            return List.of();
        }
        return departments.stream()
                .map(DepartmentAssembler::toDepartmentResponse)
                .toList();
    }

    public static SearchDepartmentCommand toSearchDepartmentCommand(SearchDepartmentRequest request) {
        if (request == null) {
            return SearchDepartmentCommand.empty();
        }
        return new SearchDepartmentCommand(
                StringUtils.trimToNull(request.getDepNo()),
                StringUtils.trimToNull(request.getDepName()),
                StringUtils.trimToNull(request.getDepLeaderEmpId()),
                normalizeList(request.getDepLayerList()));
    }

    private static List<String> normalizeList(List<String> values) {
        if (values == null) {
            return List.of();
        }
        return values.stream()
                .map(StringUtils::trimToNull)
                .filter(StringUtils::isNotBlank)
                .toList();
    }
}
