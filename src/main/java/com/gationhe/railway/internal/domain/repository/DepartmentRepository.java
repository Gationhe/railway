package com.gationhe.railway.internal.domain.repository;

import java.util.List;
import java.util.Optional;

import com.gationhe.railway.internal.domain.aggregate.DepartmentAggregate;
import com.gationhe.railway.internal.domain.vo.DepartmentSearchCriteria;

public interface DepartmentRepository {

    DepartmentAggregate save(DepartmentAggregate aggregate);

    Optional<DepartmentAggregate> findByDepNo(String depNo);

    boolean existsByDepNo(String depNo);

    List<DepartmentAggregate> search(DepartmentSearchCriteria criteria);

}
