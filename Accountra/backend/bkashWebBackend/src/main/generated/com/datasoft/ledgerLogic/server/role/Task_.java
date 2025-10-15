package com.datasoft.ledgerLogic.server.role;

import com.datasoft.ledgerLogic.server.user.model.User;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Task.class)
public abstract class Task_ extends com.datasoft.ledgerLogic.server.commons.model.Auditable_ {

	public static volatile SingularAttribute<Task, String> accessibleFor;
	public static volatile SingularAttribute<Task, User> createdBy;
	public static volatile SingularAttribute<Task, Task> superTask;
	public static volatile SingularAttribute<Task, Boolean> isMenuItem;
	public static volatile SingularAttribute<Task, Boolean> isSubTask;
	public static volatile SingularAttribute<Task, String> taskName;
	public static volatile SingularAttribute<Task, String> operationName;
	public static volatile SingularAttribute<Task, Integer> id;
	public static volatile SingularAttribute<Task, String> url;

	public static final String ACCESSIBLE_FOR = "accessibleFor";
	public static final String CREATED_BY = "createdBy";
	public static final String SUPER_TASK = "superTask";
	public static final String IS_MENU_ITEM = "isMenuItem";
	public static final String IS_SUB_TASK = "isSubTask";
	public static final String TASK_NAME = "taskName";
	public static final String OPERATION_NAME = "operationName";
	public static final String ID = "id";
	public static final String URL = "url";

}

