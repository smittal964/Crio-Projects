package com.crio.xlido.compare;
import java.util.Comparator;
import com.crio.xlido.entities.Question;

public class SortByQuestionID implements Comparator<Question>{

    @Override
    public int compare(Question arg0, Question arg1) {
        // TODO Auto-generated method stub
        return Long.compare(arg1.getQuestion_id(),arg0.getQuestion_id());
    }

    
    
}