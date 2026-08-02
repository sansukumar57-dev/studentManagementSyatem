package org.example.StudentManagemet;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class AISearchEngine {

    public List<AISearchResult> search(List<Student> students, String query) {
        String q = normalize(query);
        List<AISearchResult> results = new ArrayList<>();

        if (q.isEmpty()) {
            return results;
        }

        for (Student student : students) {
            int score = computeScore(student, q);
            if (score > 0) {
                results.add(new AISearchResult(student, score));
            }
        }

        results.sort(Comparator.comparingInt(AISearchResult::score).reversed());
        return results;
    }

    public List<String> suggest(List<Student> students, String query) {
        String q = normalize(query);
        Set<String> suggestions = new LinkedHashSet<>();

        for (Student student : students) {
            String name = normalize(student.getName());
            for (String token : name.split(" ")) {
                int distance = levenshtein(token, q);
                if (distance == 1 || (distance == 2 && q.length() >= 4)) {
                    suggestions.add(token);
                }
            }
        }
        return new ArrayList<>(suggestions);
    }

    private int computeScore(Student student, String query) {
        int score = 0;

        String name = normalize(student.getName());
        String email = normalize(student.getEmail());
        String deptName = normalize(student.getDepartment().name());
        String deptFull = normalize(student.getDepartment().getFullName());
        String id = String.valueOf(student.getId());

        if (name.equals(query)) {
            score += 100;
        } else if (name.startsWith(query)) {
            score += 85;
        } else if (name.contains(query)) {
            score += 70;
        }

        if (id.equals(query)) {
            score += 95;
        }

        if (email.contains(query)) {
            score += 60;
        }

        if (deptName.equals(query) || deptFull.equals(query)) {
            score += 75;
        } else if (deptFull.contains(query) || deptName.contains(query)) {
            score += 55;
        }

        int nameDistance = levenshtein(name, query);
        if (nameDistance > 0 && nameDistance <= 2) {
            score += Math.max(10, 50 - nameDistance * 15);
        }

        for (String token : name.split(" ")) {
            if (token.equals(query)) {
                score += 45;
            } else if (token.startsWith(query)) {
                score += 30;
            } else if (levenshtein(token, query) == 1) {
                score += 15;
            }
        }

        return score;
    }

    public static int levenshtein(String a, String b) {
        if (a == null || b == null) {
            return Math.max(a == null ? 0 : a.length(), b == null ? 0 : b.length());
        }

        int[] prev = new int[b.length() + 1];
        int[] curr = new int[b.length() + 1];

        for (int j = 0; j <= b.length(); j++) {
            prev[j] = j;
        }

        for (int i = 1; i <= a.length(); i++) {
            curr[0] = i;
            for (int j = 1; j <= b.length(); j++) {
                int cost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                curr[j] = Math.min(Math.min(curr[j - 1] + 1, prev[j] + 1), prev[j - 1] + cost);
            }
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }
        return prev[b.length()];
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase();
    }
}
