package com.datasoft.ledgerLogic.server.user;

import com.datasoft.ledgerLogic.server.commons.model.enums.ActionModel;
import com.datasoft.ledgerLogic.server.commons.model.enums.ActionType;
import com.datasoft.ledgerLogic.server.commons.model.enums.ApproveStatus;
import com.datasoft.ledgerLogic.server.file.Image;
import com.datasoft.ledgerLogic.server.user.model.User;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ModifiedInfoHistory.class)
public abstract class ModifiedInfoHistory_ extends com.datasoft.ledgerLogic.server.commons.model.Auditable_ {

	public static volatile SingularAttribute<ModifiedInfoHistory, ApproveStatus> approveStatus;
	public static volatile SingularAttribute<ModifiedInfoHistory, ActionType> actionType;
	public static volatile SingularAttribute<ModifiedInfoHistory, String> reason;
	public static volatile SingularAttribute<ModifiedInfoHistory, Image> image;
	public static volatile SingularAttribute<ModifiedInfoHistory, User> updatedBy;
	public static volatile SingularAttribute<ModifiedInfoHistory, String> data;
	public static volatile SingularAttribute<ModifiedInfoHistory, User> createdBy;
	public static volatile SingularAttribute<ModifiedInfoHistory, ActionModel> actionModel;
	public static volatile SingularAttribute<ModifiedInfoHistory, Integer> id;
	public static volatile SingularAttribute<ModifiedInfoHistory, Date> approvedAt;

	public static final String APPROVE_STATUS = "approveStatus";
	public static final String ACTION_TYPE = "actionType";
	public static final String REASON = "reason";
	public static final String IMAGE = "image";
	public static final String UPDATED_BY = "updatedBy";
	public static final String DATA = "data";
	public static final String CREATED_BY = "createdBy";
	public static final String ACTION_MODEL = "actionModel";
	public static final String ID = "id";
	public static final String APPROVED_AT = "approvedAt";

}

