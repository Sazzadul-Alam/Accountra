package com.datasoft.ledgerLogic.server.file;

import com.datasoft.ledgerLogic.server.commons.model.exception.ErrorCodes;
import com.datasoft.ledgerLogic.server.commons.model.exception.ResourceNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ImageService {

    @Autowired
    private ImageRepository imageRepository;

    public Image findById(Integer id) {
        return imageRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(id.toString(), ErrorCodes.IM_0000));
    }

    public Image save(Image image) {
        return imageRepository.save(image);
    }

}
