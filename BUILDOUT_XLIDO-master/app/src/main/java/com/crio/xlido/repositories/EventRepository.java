package com.crio.xlido.repositories;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import com.crio.xlido.entities.Event;
import com.crio.xlido.entities.User;

public class EventRepository implements IEventRepository{

    //private IEventRepository eventRepository;
    
    private final Map<Long,Event> storage=new HashMap<>();
    // private static long idCounter=0;
    private  long idCounter=0;


    public long getIdCounter() {
        return idCounter;
    }

    @Override
    public Event save(Event entity) {
        // TODO Auto-generated method stub

        Event event = new Event(entity.getOrganizer_id(),entity.getName(),++idCounter);
        storage.putIfAbsent(event.getEvent_id(),event);
        return event;
        
    }

    @Override
    public List<Event> findAll() {
        // TODO Auto-generated method stub
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Event> findById(Long id) {
        // TODO Auto-generated method stub
        return Optional.ofNullable(storage.get(id));
        
    }

    @Override
    public void deleteEvent(Event event) {
        // TODO Auto-generated method stub
        Long id=event.getEvent_id();
        storage.remove(id);
        
    }

    
    
}
