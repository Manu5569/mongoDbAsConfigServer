package com.example.mongoDbAsConfigServer.repository;

import com.example.mongoDbAsConfigServer.entity.Config;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConfigRepository extends MongoRepository<Config,Integer> {

List<Config> findByApplicationAndProfileAndLabel (String application, String profile, String label);


}
