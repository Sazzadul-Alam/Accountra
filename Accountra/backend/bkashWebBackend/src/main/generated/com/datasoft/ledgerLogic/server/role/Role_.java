package com.datasoft.ledgerLogic.server.role;

import com.datasoft.ledgerLogic.server.user.model.User;
import javax.annotation.Generated;
import javax.persistence.metamodel.SetAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Role.class)
public abstract class Role_ extends com.datasoft.ledgerLogic.server.commons.model.Auditable_ {

	public static volatile SingularAttribute<Role, User> createBy;
	public static volatile SingularAttribute<Role, User> updateBy;
	public static volatile SingularAttribute<Role, String> roleName;
	public static volatile SingularAttribute<Role, Integer> id;
	public static volatile SetAttribute<Role, Task> tasks;
	public static volatile SingularAttribute<Role, Short> status;

	public static final String CREATE_BY = "createBy";
	public static final String UPDATE_BY = "updateBy";
	public static final String ROLE_NAME = "roleName";
	public static final String ID = "id";
	public static final String TASKS = "tasks";
	public static final String STATUS = "status";

}

