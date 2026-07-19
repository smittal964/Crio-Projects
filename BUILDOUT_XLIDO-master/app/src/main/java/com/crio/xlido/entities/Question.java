package com.crio.xlido.entities;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Question implements Comparable<Question>{
    private long event_id;
    private long organizer_id;
    private String content;
    private long question_id;
    private int upvotes;
    private List<Reply> replies=new ArrayList<>();
    private Set<Long> upvotedUserIds = new HashSet<>();
    private List<Long> upvotedQuestionID=new ArrayList<>();


    public Question(long event_id, long organizer_id, String content, long question_id) {
        this.event_id = event_id;
        this.organizer_id = organizer_id;
        this.content = content;
        this.question_id = question_id;
        
    }

    

    public void setOrganizer_id(long organizer_id) {
        this.organizer_id = organizer_id;
    }



    public void setContent(String content) {
        this.content = content;
    }



    public Question(long event_id,Question otherQuestion){
        this.event_id = event_id;
        this.organizer_id = otherQuestion.organizer_id;
        this.content = otherQuestion.content;
        this.question_id = otherQuestion.question_id;
        this.replies=null;
    }
    
    public Question(List<Reply> replies, Question question){
        this.event_id=question.event_id;
        this.organizer_id=question.organizer_id;
        this.content=question.content;
        this.question_id=question.question_id;
        this.upvotes=question.getUpvotes();
        this.replies=replies;
    }

    
    public List<Reply> getReplies() {
        return replies;
    }


    public int getUpvotes() {
        return upvotes;
    }

    public void setUpvotes(int upvotes) {
        this.upvotes = upvotes;
    }



    public List<Long> getUpvotedQuestionID() {
        return upvotedQuestionID;
    }

    public long getQuestion_id() {
        return question_id;
    }

    public long getEvent_id() {
        return event_id;
    }

    public long getOrganizer_id() {
        return organizer_id;
    }

    public String getContent() {
        return content;
    }

    public Set<Long> getUpvotedUserIds() {
        return upvotedUserIds;
    }



    @Override
    public int compareTo(Question question) {
        // TODO Auto-generated method stub
        return Integer.compare(question.getUpvotes(), this.getUpvotes());

    }


}


