package com.gationhe.railway.internal.infrastructure.repository.jpa;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.data.jpa.domain.Specification;

import com.gationhe.railway.internal.domain.vo.DepartmentSearchCriteria;
import com.gationhe.railway.internal.infrastructure.persistance.DepOverviewPO;

import jakarta.persistence.criteria.Predicate;

public final class DepartmentSpecifications {

    private DepartmentSpecifications() {
    }

    public static Specification<DepOverviewPO> from(DepartmentSearchCriteria criteria) {
        DepartmentSearchCriteria searchCriteria = criteria == null
                ? DepartmentSearchCriteria.empty()
                : criteria;

        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (StringUtils.isNotBlank(searchCriteria.depNo())) {
                predicates.add(criteriaBuilder.equal(root.get("depNo"), searchCriteria.depNo()));
            }
            if (StringUtils.isNotBlank(searchCriteria.depName())) {
                predicates.add(criteriaBuilder.equal(root.get("depName"), searchCriteria.depName()));
            }
            if (StringUtils.isNotBlank(searchCriteria.depLeaderEmpId())) {
                predicates.add(criteriaBuilder.equal(root.get("depLeaderEmpId"), searchCriteria.depLeaderEmpId()));
            }
            if (!searchCriteria.depLayerList().isEmpty()) {
                predicates.add(root.get("depLayer").in(searchCriteria.depLayerList()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
