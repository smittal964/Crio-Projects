package com.crio.xlido.services;

import java.util.ArrayList;
import java.util.List;
import com.crio.xlido.entities.Event;
import com.crio.xlido.entities.Question;
import com.crio.xlido.entities.Reply;
import com.crio.xlido.entities.User;
import com.crio.xlido.repositories.IEventRepository;
import com.crio.xlido.repositories.IQuestionRepository;
import com.crio.xlido.repositories.IUserRepository;

public class QuestionService {


    private IQuestionRepository questionRepository;
    private IUserRepository userRepository;
    private IEventRepository eventRepository;


    public QuestionService(IQuestionRepository questionRepository,IUserRepository userRepository, IEventRepository eventRepository){
        this.questionRepository=questionRepository;
        this.userRepository=userRepository;
        this.eventRepository=eventRepository;
    }

    public Question addQuestion(long event_id, long organizer_id,String contentString, long question_id){

        
        Question newQuestion=new Question(event_id, organizer_id, contentString, question_id);

        userRepository.findById(organizer_id).orElseThrow(()->new RuntimeException("User with an id "+organizer_id+" does not exist"));
        eventRepository.findById(event_id).orElseThrow(()->new RuntimeException("Event with an id "+event_id+" does not exist"));

        Question question=questionRepository.save(newQuestion);


        return question;

    }

    public long deleteQuestion_ByID(long question_id, long organizer_id){


        userRepository.findById(organizer_id).orElseThrow(()->new RuntimeException("User with an id "+organizer_id+" does not exist"));
        Question question=questionRepository.findById(question_id).orElseThrow(()->new RuntimeException("Question with an id "+question_id+" does not exist"));

        questionRepository.deleteQuestion(question);

        return question.getOrganizer_id();


    }

    public void replyQuestion(long question_id, long organizer_id, String content){

        userRepository.findById(organizer_id).orElseThrow(()->new RuntimeException("User with an id "+organizer_id+" does not exist"));
        Question question=questionRepository.findById(question_id).orElseThrow(()->new RuntimeException("Question with an id "+question_id+" does not exist"));
        
        // question.setOrganizer_id(organizer_id);
        // question.setContent(content);
        //Reply reply=new Reply(organizer_id, content);
        //question.getReplies().add(reply);
        
    }

    public void getReplies(long organizer_id,long question_id, Reply reply){

        userRepository.findById(organizer_id).orElseThrow(()->new RuntimeException("User with an id "+organizer_id+" does not exist"));
        Question question=questionRepository.findById(question_id).orElseThrow(()->new RuntimeException("Question with an id "+question_id+" does not exist"));
        
        
        question.getReplies().add(reply);
        
    }

    public Question upvoteQuestion(long question_id, long organizer_id){

        userRepository.findById(organizer_id).orElseThrow(()->new RuntimeException("User with an id "+organizer_id+" does not exist"));
        Question question=questionRepository.findById(question_id).orElseThrow(()->new RuntimeException("Question with an id "+question_id+" does not exist"));
   
        //int upvotes=question.getUpvotes();
        // Check if the user has already upvoted the question
        if (question.getUpvotedUserIds().contains(organizer_id)) {
            throw new RuntimeException("User with an id " + organizer_id + " has already upvoted a question with an id " + question_id);
        }

          // Add the upvote
        question.getUpvotedUserIds().add(organizer_id);
        return question;

    }

    public void setUpvotes(long question_id){
        Question question=questionRepository.findById(question_id).orElseThrow(()->new RuntimeException("Question with an id "+question_id+" does not exist"));

         if(question.getUpvotedQuestionID().contains(question_id)){
            question.setUpvotes(question.getUpvotes()+1);
         }else{
            question.setUpvotes(1);
            question.getUpvotedQuestionID().add(question_id);
         }

         //return question.getUpvotes();
    }

    

/* 

    public Question listQuestions(long event_id, String sortBy){
        Event event=eventRepository.findById(event_id).orElseThrow(()->new RuntimeException("Event with an id "+event_id+" does not exist"));

        List<Question> questions=questionRepository.findAll();

        // long user_id=event.getOrganizer_id();

        

        // User user=userRepository.findById(user_id).orElseThrow(()->new RuntimeException("User with an id "+user_id+" does not exist"));
         long question_id=questionRepository.getQuestionID();
         Question question=questionRepository.findById(question_id).orElseThrow(()->new RuntimeException("Question with an id "+question_id+" does not exist"));

         return otherQuestion;

    
    }
    */

    
    

     






    
}
