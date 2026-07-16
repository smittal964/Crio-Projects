package com.crio.xlido.services;

import java.util.Optional;
import com.crio.xlido.entities.Event;
import com.crio.xlido.entities.User;
import com.crio.xlido.repositories.IEventRepository;
import com.crio.xlido.repositories.IUserRepository;

public class EventService{

    private IEventRepository eventRepository;
    private IUserRepository userRepository;

    public EventService(IEventRepository eventRepository,IUserRepository userRepository){
        this.eventRepository=eventRepository;
        this.userRepository=userRepository;
    }

    public Event createEvent(long organizer_id, String name, long event_id){
        Event newEvent=new Event(organizer_id, name, event_id);
        

        userRepository.findById(organizer_id).orElseThrow(()->new RuntimeException("User with an id "+organizer_id+" does not exist"));
        Event event=eventRepository.save(newEvent);
    
        return event;

    }

    





    // public void deleteByID(long event_id){
    //     //userRepository.fi
    //     //eventRepository
    //     Event event=eventRepository.findById(event_id);
    //     eventRepository.deleteEvent(event);

    // }

    public long deleteEventById(Long eventId,Long organizer_id) {

        User user=userRepository.findById(organizer_id).orElseThrow(() -> new RuntimeException("User with an id "+organizer_id+" does not exist"));
        Event event = eventRepository.findById(eventId)
                          .orElseThrow(() -> new RuntimeException("Event with an id "+eventId+" does not exist"));


        eventRepository.deleteEvent(event);

        return event.getOrganizer_id();
    }
    






}