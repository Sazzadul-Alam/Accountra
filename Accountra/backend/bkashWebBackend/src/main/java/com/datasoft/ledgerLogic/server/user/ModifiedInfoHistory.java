package com.datasoft.ledgerLogic.server.user;

import com.datasoft.ledgerLogic.server.commons.model.Auditable;
import com.datasoft.ledgerLogic.server.file.Image;
import com.datasoft.ledgerLogic.server.commons.model.Strings;
import com.datasoft.ledgerLogic.server.user.model.User;
import com.datasoft.ledgerLogic.server.commons.model.enums.ActionModel;
import com.datasoft.ledgerLogic.server.commons.model.enums.ActionType;
import com.datasoft.ledgerLogic.server.commons.model.enums.ApproveStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.DynamicUpdate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@EntityListeners(AuditingEntityListener.class)
@DynamicUpdate
public class ModifiedInfoHistory extends Auditable<ModifiedInfoHistory> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(columnDefinition = "json")
    private String data;
    @Enumerated(EnumType.STRING)
    private ApproveStatus approveStatus;
    @Enumerated(EnumType.STRING)
    private ActionModel actionModel;
    @Enumerated(EnumType.STRING)
    private ActionType actionType;
    private String reason;
    @OneToOne
    private Image image;
    @OneToOne
    private User createdBy;
    @OneToOne
    private User updatedBy;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = Strings.DATE_FORMAT)
    private Date approvedAt;

}
