package com.datasoft.ledgerLogic.server.user.model;

import com.datasoft.ledgerLogic.server.commons.config.serializer.CustomSerializer;
import com.datasoft.ledgerLogic.server.commons.model.Auditable;
import com.datasoft.ledgerLogic.server.file.Image;
import com.datasoft.ledgerLogic.server.role.Role;
import com.datasoft.ledgerLogic.server.commons.model.enums.UserStatus;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.hibernate.annotations.DynamicUpdate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.util.Set;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@EntityListeners(AuditingEntityListener.class)
@DynamicUpdate
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@JsonSerialize(using = CustomSerializer.class)
public class User extends Auditable<String> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String empId;
    private String userName;
    private String designation;
    @Column(unique = true)
    private String loginId;
    private String password;
    @Column(unique = true)
    private String email;
    private String phoneNumber;
    private String gender;
    private String ipNumber;
    private String imageUrl;
    private Boolean active;
    @Enumerated(EnumType.STRING)
    private UserStatus status;
    private String userType;
    private String roleParam;
    private Boolean isCAO;
    @OneToOne
    @JsonBackReference
    private Image image;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Role> roles;
    private String menuItem;

    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private User createBy;
    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private User updateBy;
    @Transient
    private String dashboardPrivilege;

}
