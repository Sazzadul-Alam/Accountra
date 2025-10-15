package com.datasoft.ledgerLogic.server.file;

import com.datasoft.ledgerLogic.server.commons.model.Auditable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.DynamicUpdate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

@Data
@Entity
@EntityListeners(AuditingEntityListener.class)
@DynamicUpdate
@EqualsAndHashCode(callSuper = true)
public class Image extends Auditable<Image> {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String imagePath;
    private String checkSum;
    private String hash;

}
