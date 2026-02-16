package com.example.mongoDbAsConfigServer.jks;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JksDownloadRunner {

    @Autowired
    private JksRetrieval jksRetrieval;

    /**
     * Automatically runs after Spring context is initialized.
     * Downloads "dummy.jks" from GridFS to the specified directory.
     */
    @PostConstruct
    public void download() {
        String outputDir = "C:\\Users\\javal\\Downloads"; // Change if needed
        try {
            jksRetrieval.retrieveJks(outputDir);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Failed to download dummy.jks from GridFS.");
        }
    }
}
