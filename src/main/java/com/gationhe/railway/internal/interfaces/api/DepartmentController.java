package com.gationhe.railway.internal.interfaces.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gationhe.railway.internal.application.service.DepartmentApplicationService;
import com.gationhe.railway.internal.interfaces.assembler.DepartmentAssembler;
import com.gationhe.railway.internal.interfaces.dto.CreateDepartmentRequest;
import com.gationhe.railway.internal.interfaces.dto.DepartmentResponse;
import com.gationhe.railway.internal.interfaces.dto.SearchDepartmentRequest;
import com.gationhe.railway.internal.interfaces.dto.UpdateDepartmentRequest;
import com.gationhe.railway.shared.dto.Req;
import com.gationhe.railway.shared.dto.Resp;
import com.gationhe.railway.shared.dto.RespInfo;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/department")
public class DepartmentController {

    /** DepartmentApplicationService */
    private final DepartmentApplicationService departmentApplicationService;

    /**
     * 新增單位資料
     * 
     * @param request 請求資料
     * @return
     */
    @PostMapping("/create")
    public Resp<DepartmentResponse> createDepartment(
            @Valid @RequestBody Req<CreateDepartmentRequest> request) {
        return new Resp<DepartmentResponse>(
                RespInfo.successRespInfo(),
                DepartmentAssembler.toDepartmentResponse(departmentApplicationService.createDepartment(
                        DepartmentAssembler.toCreateDepartmentCommand(request.getTranrq()))));
    }

    /**
     * 更新單位資料
     * 
     * @param request 請求資料
     * @return
     */
    @PostMapping("/update")
    public Resp<DepartmentResponse> updateDepartment(
            @Valid @RequestBody Req<UpdateDepartmentRequest> request) {
        return new Resp<DepartmentResponse>(
                RespInfo.successRespInfo(),
                DepartmentAssembler.toDepartmentResponse(departmentApplicationService.updateDepartment(
                        DepartmentAssembler.toUpdateDepartmentCommand(request.getTranrq()))));
    }

    /**
     * 條件查詢多筆單位資料
     * 
     * @param request 請求資料
     * @return 符合條件的單位資料列表
     */
    @PostMapping("/search")
    public Resp<List<DepartmentResponse>> searchDepartments(
            @Valid @RequestBody Req<SearchDepartmentRequest> request) {
        return new Resp<List<DepartmentResponse>>(
                RespInfo.successRespInfo(),
                DepartmentAssembler.toDepartmentResponseList(departmentApplicationService.searchDepartments(
                        DepartmentAssembler.toSearchDepartmentCommand(request.getTranrq()))));
    }

    /**
     * 查詢單筆單位資料
     * 
     * @param depNo 單位代號
     * @return
     */
    @GetMapping("/{depNo}")
    public Resp<DepartmentResponse> getDepartment(@PathVariable("depNo") String depNo) {
        return new Resp<DepartmentResponse>(
                RespInfo.successRespInfo(),
                DepartmentAssembler.toDepartmentResponse(departmentApplicationService.getDepartment(depNo)));
    }
}
