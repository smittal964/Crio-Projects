package com.crio.starter.repository;

import com.crio.starter.data.MemeEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MemeRepository extends MongoRepository<MemeEntity, String> {
    
    boolean existsByNameAndUrlAndCaption(String name, String url, String caption);
    
    List<MemeEntity> findTop100ByOrderByIdDesc();
}
