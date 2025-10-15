package com.datasoft.ledgerLogic.server.user.model;

import com.datasoft.ledgerLogic.server.commons.model.enums.UserStatus;
import com.datasoft.ledgerLogic.server.file.Image;
import com.datasoft.ledgerLogic.server.role.Role;
import javax.annotation.Generated;
import javax.persistence.metamodel.SetAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(User.class)
public abstract class User_ extends com.datasoft.ledgerLogic.server.commons.model.Auditable_ {

	public static volatile SingularAttribute<User, String> empId;
	public static volatile SingularAttribute<User, Image> image;
	public static volatile SingularAttribute<User, String> loginId;
	public static volatile SingularAttribute<User, String> ipNumber;
	public static volatile SingularAttribute<User, String> gender;
	public static volatile SetAttribute<User, Role> roles;
	public static volatile SingularAttribute<User, Boolean> active;
	public static volatile SingularAttribute<User, String> userName;
	public static volatile SingularAttribute<User, String> menuItem;
	public static volatile SingularAttribute<User, String> password;
	public static volatile SingularAttribute<User, User> createBy;
	public static volatile SingularAttribute<User, String> phoneNumber;
	public static volatile SingularAttribute<User, User> updateBy;
	public static volatile SingularAttribute<User, String> imageUrl;
	public static volatile SingularAttribute<User, Integer> id;
	public static volatile SingularAttribute<User, String> designation;
	public static volatile SingularAttribute<User, String> userType;
	public static volatile SingularAttribute<User, Boolean> isCAO;
	public static volatile SingularAttribute<User, String> roleParam;
	public static volatile SingularAttribute<User, String> email;
	public static volatile SingularAttribute<User, UserStatus> status;

	public static final String EMP_ID = "empId";
	public static final String IMAGE = "image";
	public static final String LOGIN_ID = "loginId";
	public static final String IP_NUMBER = "ipNumber";
	public static final String GENDER = "gender";
	public static final String ROLES = "roles";
	public static final String ACTIVE = "active";
	public static final String USER_NAME = "userName";
	public static final String MENU_ITEM = "menuItem";
	public static final String PASSWORD = "password";
	public static final String CREATE_BY = "createBy";
	public static final String PHONE_NUMBER = "phoneNumber";
	public static final String UPDATE_BY = "updateBy";
	public static final String IMAGE_URL = "imageUrl";
	public static final String ID = "id";
	public static final String DESIGNATION = "designation";
	public static final String USER_TYPE = "userType";
	public static final String IS_CA_O = "isCAO";
	public static final String ROLE_PARAM = "roleParam";
	public static final String EMAIL = "email";
	public static final String STATUS = "status";

}

