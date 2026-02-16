package com.example.mongoDbAsConfigServer.jks;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.io.FileNotFoundException;

@Component
public class JksStore {

    @Autowired
    private GridFsTemplate gridFsTemplate;

    // Method to store the JKS file
    public ObjectId storeJks() throws FileNotFoundException {
        // Load from classpath (resources folder)
        InputStream input = getClass().getClassLoader().getResourceAsStream("dummy.jks");

        if (input == null) {
            throw new FileNotFoundException("dummy.jks not found in resources folder!");
        }

        // Store the file in GridFS
        ObjectId fileId = gridFsTemplate.store(input, "dummy.jks", "application/octet-stream");
        return fileId;
    }
}
