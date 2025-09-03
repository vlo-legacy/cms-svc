package vn.f19.truecaller.fw.utils;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FileUrlUtils {

    @Value("${file.endpoint}")
    private String endpoint;

    private static String fileEndpoint;

    @PostConstruct
    public void init() {
        fileEndpoint = endpoint;
    }

    public static String buildFileUrl(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            return null;
        }

        return String.format("%s?filePath=%s", fileEndpoint, filePath);
    }
} 