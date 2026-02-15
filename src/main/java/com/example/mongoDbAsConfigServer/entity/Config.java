package com.example.mongoDbAsConfigServer.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Map;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "Config_properties")
public class Config {
    private String application;
    private String profile;
    private String label;
    private Map<String,String> propertySource;

}