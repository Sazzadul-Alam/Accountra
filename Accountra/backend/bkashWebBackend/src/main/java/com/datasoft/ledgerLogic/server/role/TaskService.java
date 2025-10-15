package com.datasoft.ledgerLogic.server.role;

import com.datasoft.ledgerLogic.server.commons.model.exception.ErrorCodes;
import com.datasoft.ledgerLogic.server.commons.model.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public Optional<Task> findById(Integer id) {
        return Optional.ofNullable(taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(id.toString(), ErrorCodes.U_0000)));
    }

    public Iterable<Task> findAllSuperTask() {
        return taskRepository.findByIsSubTaskFalse();
    }

    public Iterable<Task> findAllSubTask() {
        return taskRepository.findByIsSubTaskTrue();
    }

}
