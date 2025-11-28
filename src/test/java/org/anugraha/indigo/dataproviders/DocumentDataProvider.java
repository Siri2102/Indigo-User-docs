package org.anugraha.indigo.dataproviders;

import org.anugraha.indigo.utils.ConfigReader;
import org.testng.annotations.DataProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;

public class DocumentDataProvider {

    @DataProvider(name = "documentData")
    public Object[][] getDocumentData() {
        List<Object[]> data = new ArrayList<>();
        
        // Load all properties
        Properties props = ConfigReader.getAllProperties();
        
        // Find all keys starting with "user"
        Set<String> keys = props.stringPropertyNames();
        int totalUsers = (int) keys.stream()
                .filter(k -> k.matches("user\\d+\\.id"))
                .count();

        // Loop through users dynamically
        for (int i = 1; i <= totalUsers; i++) {
            String prefix = "user" + i;
            
            // ✅ Convert relative paths to absolute paths
            String filePath = ConfigReader.getProperty(prefix + ".doc.file");
            String updatedFilePath = ConfigReader.getProperty(prefix + ".doc.updated.file");
            
            // ✅ Convert to absolute paths
            String absoluteFilePath = new File(filePath).getAbsolutePath();
            String absoluteUpdatedFilePath = new File(updatedFilePath).getAbsolutePath();
            
            data.add(new Object[]{
                ConfigReader.getProperty(prefix + ".id"),
                ConfigReader.getProperty(prefix + ".doc.type"),
                ConfigReader.getProperty(prefix + ".doc.license"),
                ConfigReader.getProperty(prefix + ".doc.updated.license"),
                absoluteFilePath,
                absoluteUpdatedFilePath
            });
        }

        return data.toArray(new Object[0][0]);
    }
}

