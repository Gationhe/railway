package com.gationhe.railway.internal.infrastructure.mapper;

import com.gationhe.railway.internal.domain.aggregate.DepartmentAggregate;
import com.gationhe.railway.internal.infrastructure.persistance.DepOverviewPO;
import com.gationhe.railway.shared.exception.DataMappingException;

public final class DepartmentMapper {

    public static DepOverviewPO toPO(DepartmentAggregate aggregate) {
        if (aggregate == null) {
            return null;
        }
        try {
            DepOverviewPO po = new DepOverviewPO();
            po.setDepNo(aggregate.getDepNo());
            po.setDepName(aggregate.getDepName());
            po.setDepLeaderEmpId(aggregate.getDepLeaderEmpId());
            po.setDepLayer(aggregate.getDepLayer());
            po.setUpperDep(aggregate.getUpperDep());
            return po;
        } catch (RuntimeException e) {
            throw new DataMappingException("轉換單位資料至持久化物件失敗", e);
        }
    }

    public static DepartmentAggregate toAggregate(DepOverviewPO po) {
        if (po == null) {
            return null;
        }
        try {
            return DepartmentAggregate.restore(
                    po.getDepNo(),
                    po.getDepName(),
                    po.getDepLeaderEmpId(),
                    po.getDepLayer(),
                    po.getUpperDep());
        } catch (RuntimeException e) {
            throw new DataMappingException("轉換持久化物件至單位資料失敗", e);
        }
    }
}
