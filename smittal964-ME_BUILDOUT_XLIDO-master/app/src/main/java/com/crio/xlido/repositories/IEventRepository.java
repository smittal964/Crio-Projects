package com.crio.xlido.repositories;

import java.util.List;
import java.util.Optional;
import com.crio.xlido.entities.Event;

public interface IEventRepository {

    long getIdCounter();
    Event save(Event event);
    List<Event> findAll();
    Optional<Event> findById(Long id);
    void deleteEvent(Event event);
    
}
