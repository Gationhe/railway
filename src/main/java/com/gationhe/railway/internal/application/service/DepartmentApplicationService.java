package com.gationhe.railway.internal.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gationhe.railway.internal.application.command.CreateDepartmentCommand;
import com.gationhe.railway.internal.application.command.SearchDepartmentCommand;
import com.gationhe.railway.internal.application.command.UpdateDepartmentCommand;
import com.gationhe.railway.internal.application.result.DepartmentResult;
import com.gationhe.railway.internal.domain.aggregate.DepartmentAggregate;
import com.gationhe.railway.internal.domain.repository.DepartmentRepository;
import com.gationhe.railway.internal.domain.vo.DepartmentSearchCriteria;
import com.gationhe.railway.shared.exception.DataNotFoundException;
import com.gationhe.railway.shared.exception.InvalidInputException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DepartmentApplicationService {

    private final DepartmentRepository departmentRepository;

    /**
     * 建立單位資料
     * 
     * @param command 建立單位資料命令
     * @return 建立單位資料結果
     */
    @Transactional(rollbackFor = Exception.class)
    public DepartmentResult createDepartment(CreateDepartmentCommand command) {
        if (departmentRepository.existsByDepNo(command.depNo())) {
            throw new InvalidInputException("單位代號已存在：" + command.depNo());
        }

        DepartmentAggregate department = DepartmentAggregate.create(
                command.depNo(),
                command.depName(),
                command.depLeaderEmpId(),
                command.depLayer(),
                command.upperDep());

        return DepartmentResult.from(departmentRepository.save(department));
    }

    /**
     * 更新單位資料
     * 
     * @param command 更新單位資料命令
     * @return 更新單位資料結果
     */
    @Transactional(rollbackFor = Exception.class)
    public DepartmentResult updateDepartment(UpdateDepartmentCommand command) {
        DepartmentAggregate department = departmentRepository.findByDepNo(command.depNo())
                .orElseThrow(() -> new DataNotFoundException("查無單位資料，單位代號為：" + command.depNo()));

        department.update(
                command.depName(),
                command.depLeaderEmpId(),
                command.depLayer(),
                command.upperDep());

        return DepartmentResult.from(departmentRepository.save(department));
    }

    /**
     * 查詢單筆單位資料
     * 
     * @param depNo 單位代號
     * @return 查詢單位資料結果
     */
    @Transactional(readOnly = true)
    public DepartmentResult getDepartment(String depNo) {
        return departmentRepository.findByDepNo(depNo)
                .map(DepartmentResult::from)
                .orElseThrow(() -> new DataNotFoundException("查無單位資料，單位代號為：" + depNo));
    }

    /**
     * 條件查詢多筆單位資料
     * 
     * @param command 查詢條件
     * @return 符合條件的單位資料列表
     */
    @Transactional(readOnly = true)
    public List<DepartmentResult> searchDepartments(SearchDepartmentCommand command) {
        SearchDepartmentCommand searchCommand = command == null ? SearchDepartmentCommand.empty() : command;

        return departmentRepository.search(new DepartmentSearchCriteria(
                searchCommand.depNo(),
                searchCommand.depName(),
                searchCommand.depLeaderEmpId(),
                searchCommand.depLayerList())).stream()
                .map(DepartmentResult::from)
                .toList();
    }
}
