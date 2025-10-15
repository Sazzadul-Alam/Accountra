package com.datasoft.ledgerLogic.server.file;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Image.class)
public abstract class Image_ extends com.datasoft.ledgerLogic.server.commons.model.Auditable_ {

	public static volatile SingularAttribute<Image, String> imagePath;
	public static volatile SingularAttribute<Image, String> checkSum;
	public static volatile SingularAttribute<Image, Integer> id;
	public static volatile SingularAttribute<Image, String> hash;

	public static final String IMAGE_PATH = "imagePath";
	public static final String CHECK_SUM = "checkSum";
	public static final String ID = "id";
	public static final String HASH = "hash";

}

