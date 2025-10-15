package com.datasoft.ledgerLogic.server.file;

import com.datasoft.ledgerLogic.server.commons.model.CommonProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Images extends CommonProperties {

    private Integer id;
    private String checkSum;
    private String hash;
    private String imagePath;
    private String contentType;
    private Integer objectId;
    private String objectType;
    private String name;
    private String size;
    // Foreign keys
    private Integer userId;
    private String originalFileName;
}
