package com.crio.xlido.repositories;

import java.util.List;
import java.util.Optional;
import com.crio.xlido.entities.Question;

public interface IQuestionRepository {

    public long getQuestionID();
    Question save(Question question);
    List<Question> findAll();
    Optional<Question> findById(Long id);
    void deleteQuestion(Question question);
    
    
    
}
