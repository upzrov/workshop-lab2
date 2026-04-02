package org.example;

class Task2 {

    private String originalText;
    private String[] words;

    public Task2(String text) {
        this.originalText = text;
        this.words = text.trim().split("[\\s,.\t!?;:]+");
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result
            .append("Text before processing:\n")
            .append(originalText)
            .append("\n\n");
        result.append("Text after processing (extracted words):\n");

        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(word).append("\n");
            }
        }

        return result.toString();
    }
}
