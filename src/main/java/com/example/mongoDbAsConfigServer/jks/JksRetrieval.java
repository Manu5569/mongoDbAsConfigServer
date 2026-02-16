package com.example.mongoDbAsConfigServer.jks;

import com.mongodb.client.gridfs.model.GridFSFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.gridfs.GridFsResource;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Component
public class JksRetrieval {

    @Autowired
    private GridFsTemplate gridFsTemplate;

    public void retrieveJks(String outputDir) throws IOException {
        GridFSFile gridFSFile = gridFsTemplate.findOne(
                Query.query(Criteria.where("filename").is("dummy.jks")));

        if (gridFSFile == null) {
            throw new IOException("File 'dummy.jks' not found in GridFS");
        }

        GridFsResource resource = gridFsTemplate.getResource(gridFSFile);

        // Ensure outputDir ends with separator
        if (!outputDir.endsWith("\\") && !outputDir.endsWith("/")) {
            outputDir += System.getProperty("file.separator");
        }

        // Full path including filename
        String outputPath = outputDir + "dummy.jks";

        // Copy with overwrite
        Files.copy(resource.getInputStream(), Paths.get(outputPath), StandardCopyOption.REPLACE_EXISTING);

        System.out.println("dummy.jks retrieved from GridFS and saved to " + outputPath);
    }
}
