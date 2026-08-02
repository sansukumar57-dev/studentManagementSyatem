package org.example.StudentManagemet;

public record AISearchResult(Student student, int score) {
    @Override
    public String toString() {
        return String.format("%s | Department: %s | Email: %s | Relevance: %d%%",
                student.getName(),
                student.getDepartment().name(),
                student.getEmail(),
                Math.min(100, score));
    }
}
