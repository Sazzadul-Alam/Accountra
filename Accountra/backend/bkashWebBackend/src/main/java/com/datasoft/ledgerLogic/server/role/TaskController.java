package com.datasoft.ledgerLogic.server.role;

import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Slf4j
@RequestMapping("/task")
@Api("Operations about task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/list")
    public Iterable<Task> findAllTask() {
        return taskService.findAllSubTask();
    }

    @GetMapping("/superTask")
    public Iterable<Task> getAllSuperTask() {
        return taskService.findAllSuperTask();
    }

}
