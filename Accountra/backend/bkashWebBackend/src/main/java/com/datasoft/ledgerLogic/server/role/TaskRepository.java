package com.datasoft.ledgerLogic.server.role;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface TaskRepository extends CrudRepository<Task, Integer> {

    List<? extends Task> findAllBySuperTaskId(Integer id);

    Iterable<Task> findByIsSubTaskFalse();

    Iterable<Task> findByIsSubTaskTrue();

    Task findByUrl(String url);

}
