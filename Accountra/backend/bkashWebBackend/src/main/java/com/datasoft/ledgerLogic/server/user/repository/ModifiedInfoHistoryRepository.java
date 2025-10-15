package com.datasoft.ledgerLogic.server.user.repository;

import com.datasoft.ledgerLogic.server.commons.model.enums.ActionModel;
import com.datasoft.ledgerLogic.server.commons.model.enums.ApproveStatus;
import com.datasoft.ledgerLogic.server.user.ModifiedInfoHistory;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ModifiedInfoHistoryRepository extends CrudRepository<ModifiedInfoHistory, Integer> {
    List<ModifiedInfoHistory> findByActionModelAndApproveStatusOrderByCreatedAtDesc(ActionModel actionModel, ApproveStatus approveStatus);
}
