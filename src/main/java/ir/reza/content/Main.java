package ir.reza.content;

import ir.reza.content.entity.Article;
import ir.reza.content.entity.Content;
import ir.reza.content.repository.ContentRepository;

public class Main {

    public static void main(String[] args) {

        ContentRepository repository =
                new ContentRepository();

        // =========================
        // Create Content
        // =========================

        Content article = new Article(
                "Introduction to Java",
                10,
                1500,
                "Technology"
        );

        // =========================
        // Persist Content
        // =========================

        repository.save(article);

        System.out.println(
                "Initial State: "
                        + article.getStatus()
        );


        // =========================
        // Draft -> Review
        // =========================

        article.submitForReview();

        System.out.println(
                "After Submit: "
                        + article.getStatus()
        );


        // =========================
        // Review -> Published
        // =========================

        article.approve();

        System.out.println(
                "After Approve: "
                        + article.getStatus()
        );


        // =========================
        // Published -> Archived
        // =========================

        article.archive();

        System.out.println(
                "After Archive: "
                        + article.getStatus()
        );


        // =========================
        // Load From Database
        // =========================

        System.out.println(
                "\n=== State After Loading From Database ==="
        );

        Content loadedContent =
                repository.findById(article.getId())
                        .orElseThrow();

        System.out.println(
                "Title: "
                        + loadedContent.getTitle()
        );

        System.out.println(
                "Status: "
                        + loadedContent.getStatus()
        );

        System.out.println(
                "State: "
                        + loadedContent.getState()
                        .getClass()
                        .getSimpleName()
        );
    }
}