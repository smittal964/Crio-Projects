package com.crio.xlido.repositories;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import com.crio.xlido.entities.Question;

public class QuestionRepository implements IQuestionRepository{


    Map<Long, Question> map=new HashMap<>();
    Map<Long, Integer> storage=new HashMap<>();


    // static int question_id=0;

    int question_id=0;

    
    public long getQuestionID() {
        return question_id;
    }

    @Override
    public Question save(Question question) {
        // TODO Auto-generated method stub
        Question question2=new Question(question.getEvent_id(),question.getOrganizer_id(),question.getContent(),++question_id);
        map.putIfAbsent(question2.getQuestion_id(),question2);

        return question2;
        
    }

    @Override
    public List<Question> findAll() {
        // TODO Auto-generated method stub
        return new ArrayList<>(map.values());
    }


    @Override
    public Optional<Question> findById(Long id) {
        // TODO Auto-generated method stub
        return Optional.ofNullable(map.get(id));
    }

    @Override
    public void deleteQuestion(Question question) {
        // TODO Auto-generated method stub
        long question_id=question.getQuestion_id();
        map.remove(question_id);

    }

    

    


    

    
    
}
