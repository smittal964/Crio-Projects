package com.crio.xlido.compare;

import java.util.Comparator;
import com.crio.xlido.entities.Question;

public class SortByUpvotes implements Comparator<Question>{

    @Override
    public int compare(Question arg0, Question arg1) {
        // TODO Auto-generated method stub
        return Integer.compare(arg1.getUpvotes(),arg0.getUpvotes());
    }

    
    
}
