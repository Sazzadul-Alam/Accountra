package com.datasoft.ledgerLogic.server.commons.config.serializer;

import com.datasoft.ledgerLogic.server.role.Role;
import com.datasoft.ledgerLogic.server.role.Task;
import com.datasoft.ledgerLogic.server.user.model.User;
import com.datasoft.ledgerLogic.server.commons.utils.Utils;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.Hibernate;
import org.hibernate.proxy.HibernateProxy;
import org.springframework.util.ReflectionUtils;

import java.io.IOException;

@Slf4j
public class CustomSerializer<T> extends StdSerializer<T> {
	protected CustomSerializer() {
		this(null);
	}

	protected CustomSerializer(Class<T> t) {
		super(t);
	}
//
//	@Override
//	public void serialize(User value, JsonGenerator gen, SerializerProvider provider) throws IOException {
//
//		gen.writeStartObject();
//	}

	/**
	 * Serialize JSON content into the value type this serializer handles.
	 *
	 * @param value    the source value
	 * @param jgen     the JSON generator
	 * @param provider the serializer provider
	 * @throws IOException on error
	 */
	@Override
	public void serialize(T value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
		if (value == null) {
			jgen.writeNull();
			return;
		}

//		Class<?> clazz = value.getClass();
//
//		ReflectionUtils.doWithFields(clazz, field -> log.info("Class: {} >> field: {}", clazz.getName(), field.getName()));
//
//		User createdBy = new User();
//		User updatedBy = new User();
//		if (u.getCreateBy() != null) {
//			createdBy.setUserName(u.getCreateBy().getUserName());
//			createdBy.setId(u.getCreateBy().getId());
//			u.setCreateBy(createdBy);
//		}
//		if (u.getUpdateBy() != null) {
//			updatedBy.setUserName(u.getUpdateBy().getUserName());
//			updatedBy.setId(u.getUpdateBy().getId());
//			u.setUpdateBy(updatedBy);
//		}
		jgen.writeStartObject();
//		log.info("Current Object: {}", value.getClass());
		value = initializeAndUnproxy(value);
		T finalValue = value;
		ReflectionUtils.doWithFields(value.getClass(), field -> {
//			log.info("Currently inspecting field {}", field.getName());
			try {
				if (field.getType() == User.class) {
					field.setAccessible(true);
					User saved = (User) field.get(finalValue);
					User by = new User();
					by.setUserName(saved.getUserName());
					by.setId(saved.getId());
					field.set(finalValue, by);
				}
				if (field.getType() == Role.class) {
					field.setAccessible(true);
					Role saved = (Role) field.get(finalValue);
					Role role = new Role();
					role.setId(saved.getId());
					role.setRoleName(saved.getRoleName());
					field.set(finalValue, role);
				}
				if (field.getType() == Task.class) {
					field.setAccessible(true);
					Task superTask = new Task();
					Task saved = (Task) field.get(finalValue);
					superTask.setId(saved.getId());
					superTask.setTaskName(saved.getTaskName());
					field.set(finalValue, superTask);
				}

				Utils.writeInJson(field, finalValue, jgen, provider);
			} catch (IOException e) {
				log.error("Encountered exception while attempting to write field in JSON");
				log.error("Field: {}", field);
				log.error("Exception: {}", e.getLocalizedMessage());
//				e.printStackTrace();
			}
		}, field -> {
			try {
				field.setAccessible(true);
				return field.get(finalValue) != null && !field.isAnnotationPresent(JsonIgnore.class);
			} catch (IllegalAccessException e) {
				e.printStackTrace();
				return false;
			}
		});
		jgen.writeEndObject();
	}

	public static <T> T initializeAndUnproxy(T entity) {
		if (entity == null) {
			throw new
					NullPointerException("Entity passed for initialization is null");
		}

		Hibernate.initialize(entity);
		if (entity instanceof HibernateProxy) {
			entity = (T) ((HibernateProxy) entity).getHibernateLazyInitializer()
					.getImplementation();
		}
		return entity;
	}

}