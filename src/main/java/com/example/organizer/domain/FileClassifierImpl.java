package com.example.organizer.domain;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class FileClassifierImpl implements FileClassifier {
    @Override
    public Map<String, String> classify(Path file) {
        Map<String, String> attrs = new HashMap<>();
        String fileName = file.getFileName().toString();
        int dot = fileName.lastIndexOf('.');
        String ext = (dot == -1) ? "" : fileName.substring(dot + 1).toLowerCase();
        attrs.put("extension", ext);
        attrs.put("name", fileName);
        // Basic category mapping
        switch (ext) {
            case "pdf":
            case "doc":
            case "docx":
            case "txt":
                attrs.put("category", "document");
                break;
            case "jpg":
            case "jpeg":
            case "png":
            case "gif":
                attrs.put("category", "image");
                break;
            case "mp4":
            case "mkv":
            case "avi":
                attrs.put("category", "video");
                break;
            default:
                attrs.put("category", "other");
        }
        return attrs;
    }
}
