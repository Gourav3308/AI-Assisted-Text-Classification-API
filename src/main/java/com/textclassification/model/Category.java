package com.textclassification.model;

public enum Category {
    COMPLAINT("Complaint"),
    QUERY("Query"),
    FEEDBACK("Feedback"),
    OTHER("Other");
    
    private final String value;
    
    Category(String value) {
        this.value = value;
    }
    
    public String getValue() {
        return value;
    }
    
    public static Category fromString(String text) {
        if (text == null) {
            return OTHER;
        }
        
        String lowerText = text.toLowerCase().trim();
        
        // Direct match
        for (Category category : Category.values()) {
            if (category.getValue().equalsIgnoreCase(text)) {
                return category;
            }
        }
        
        // Fuzzy matching
        if (lowerText.contains("complaint") || lowerText.contains("problem") || 
            lowerText.contains("issue") || lowerText.contains("error") ||
            lowerText.contains("wrong") || lowerText.contains("bad")) {
            return COMPLAINT;
        }
        
        if (lowerText.contains("query") || lowerText.contains("question") || 
            lowerText.contains("ask") || lowerText.contains("how") ||
            lowerText.contains("what") || lowerText.contains("when") ||
            lowerText.contains("where") || lowerText.contains("why")) {
            return QUERY;
        }
        
        if (lowerText.contains("feedback") || lowerText.contains("review") || 
            lowerText.contains("suggestion") || lowerText.contains("comment") ||
            lowerText.contains("opinion") || lowerText.contains("rating")) {
            return FEEDBACK;
        }
        
        return OTHER;
    }
}

