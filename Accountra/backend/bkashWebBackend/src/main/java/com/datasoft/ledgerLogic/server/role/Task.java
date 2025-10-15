package com.datasoft.ledgerLogic.server.role;

import com.datasoft.ledgerLogic.server.commons.config.serializer.CustomSerializer;
import com.datasoft.ledgerLogic.server.commons.model.Auditable;
import com.datasoft.ledgerLogic.server.user.model.User;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicUpdate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

@Entity
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@EntityListeners(AuditingEntityListener.class)
@DynamicUpdate
//@JsonIdentityInfo(generator = ObjectIdGenerators.UUIDGenerator.class)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@JsonSerialize(using = CustomSerializer.class)
public class Task extends Auditable<Task> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Boolean isSubTask;
    @ManyToOne(fetch = FetchType.LAZY)
//    @JsonBackReference
//    @JsonManagedReference
    private Task superTask;
    private String taskName;
    @ManyToOne(fetch = FetchType.LAZY)
//    @JsonBackReference
    @EqualsAndHashCode.Exclude
    private User createdBy;

    private String url;

    @Column(columnDefinition = "boolean default true")
    private Boolean isMenuItem;
    private String accessibleFor;
    private String operationName;
}
