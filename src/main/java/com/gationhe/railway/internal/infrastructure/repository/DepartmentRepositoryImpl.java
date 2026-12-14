package com.gationhe.railway.internal.infrastructure.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.gationhe.railway.internal.domain.aggregate.DepartmentAggregate;
import com.gationhe.railway.internal.domain.repository.DepartmentRepository;
import com.gationhe.railway.internal.domain.vo.DepartmentSearchCriteria;
import com.gationhe.railway.internal.infrastructure.mapper.DepartmentMapper;
import com.gationhe.railway.internal.infrastructure.repository.jpa.DepOverviewRepository;
import com.gationhe.railway.internal.infrastructure.repository.jpa.DepartmentSpecifications;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class DepartmentRepositoryImpl implements DepartmentRepository {

    private final DepOverviewRepository depOverviewRepository;

    @Override
    public DepartmentAggregate save(DepartmentAggregate aggregate) {
        return DepartmentMapper.toAggregate(
                depOverviewRepository.save(DepartmentMapper.toPO(aggregate)));
    }

    @Override
    public Optional<DepartmentAggregate> findByDepNo(String depNo) {
        return depOverviewRepository.findById(depNo).map(DepartmentMapper::toAggregate);
    }

    @Override
    public boolean existsByDepNo(String depNo) {
        return depOverviewRepository.existsById(depNo);
    }

    @Override
    public List<DepartmentAggregate> search(DepartmentSearchCriteria criteria) {
        return depOverviewRepository
                .findAll(DepartmentSpecifications.from(criteria), Sort.by(Sort.Direction.ASC, "depNo"))
                .stream()
                .map(DepartmentMapper::toAggregate)
                .toList();
    }
}
