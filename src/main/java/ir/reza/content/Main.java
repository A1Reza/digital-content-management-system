package ir.reza.content;

import ir.reza.content.entity.Article;
import ir.reza.content.entity.Content;

public class Main {

    public static void main(String[] args) {

        // =========================
        // Create Content
        // =========================

        Content article = new Article(
                "Introduction to Java",
                10,
                1500,
                "Technology"
        );

        System.out.println("Initial State: "
                + article.getStatus());


        // =========================
        // Draft -> Review
        // =========================

        article.submitForReview();

        System.out.println("After Submit: "
                + article.getStatus());


        // =========================
        // Review -> Published
        // =========================

        article.approve();

        System.out.println("After Approve: "
                + article.getStatus());


        // =========================
        // Published -> Archived
        // =========================

        article.archive();

        System.out.println("After Archive: "
                + article.getStatus());
    }
}