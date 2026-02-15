package com.example.mongoDbAsConfigServer.repository;

import com.example.mongoDbAsConfigServer.entity.Config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.config.environment.Environment;
import org.springframework.cloud.config.environment.PropertySource;
import org.springframework.cloud.config.server.environment.EnvironmentRepository;
import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Component
public class MongoEnvironmentRepository implements EnvironmentRepository {

    @Autowired
    ConfigRepository configRepository;

    @Override
    public Environment findOne(String application, String profile, String label) {
        if (label == null) {
            label = "master";
        }
        List<Config> props = configRepository.findByApplicationAndProfileAndLabel(application, profile, label);
        HashMap<String, Object> source = new HashMap<>();
        for (Config prop : props) {
            Map<String, String> propertySource = prop.getPropertySource();
            if (propertySource != null) {
                source.putAll(propertySource);
            }
        }
        Environment environment = new Environment(application, profile, label, null, null);
        PropertySource propertySource = new PropertySource("configs", source);
        environment.add(propertySource);

        return environment;
    }
}
