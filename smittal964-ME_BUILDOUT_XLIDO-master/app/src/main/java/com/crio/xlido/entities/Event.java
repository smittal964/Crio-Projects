package com.crio.xlido.entities;

public class Event {
    
    private final long organizer_id;
    private final String name;
    private final long event_id;

    


    public Event(long organizer_id, String name, long event_id) {
        this.organizer_id = organizer_id;
        this.name = name;
        this.event_id=event_id;
    }

    public Event(long organizer_id, Event event){
        this.organizer_id=organizer_id;
        this.name=event.getName();
        this.event_id=event.getEvent_id();
        
    }

    public long getEvent_id() {
        return event_id;
    }


    public long getOrganizer_id() {
        return organizer_id;
    }

    public String getName() {
        return name;
    }

    

    
    
}
